package org.logger.service;

import org.logger.data.DataStore;
import org.logger.data.FileStore;
import org.logger.enums.Severity;
import org.logger.pojo.Log;
import org.logger.utils.DeepCopyUtil;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeoutException;


public class Logger {

    private final DataStore fileStore=new FileStore();

    private final Set<Log> logTrackSet=new HashSet<>();

    private final Queue<Set<Log>>  logProcessingQueue= new ArrayDeque<>();

    private  Integer timeOut;

    private   static Logger logger=null;

    private  Logger(){};

    ExecutorService executorService= Executors.newFixedThreadPool(10);

    public static  Logger getInstance(){

        if(logger==null){

            logger=new Logger();
        }

        return  logger;
    }

    public  void  addLog(Log log){
        synchronized (Logger.class) {
            Timestamp timestamp = new Timestamp(LocalDateTime.now().toEpochSecond(ZoneOffset.UTC));
            Thread currentThread = Thread.currentThread();
            StackTraceElement[] elements = currentThread.getStackTrace();
            StringBuilder stackTraceBuilder = new StringBuilder();
            int counter=0;
            for (StackTraceElement element : elements) {
                if (counter==0){
                    stackTraceBuilder.append(element.toString()).append("\n");
                    counter=1;
                }
                else {
                    stackTraceBuilder.append("\tat").append(element.toString()).append("\n");
                }
            }
            String stackTraceString = stackTraceBuilder.toString();
            log.setStackTrace(stackTraceString);
            log.setTimestamp(timestamp);
            log.setThreadId(Long.toString(currentThread.getId()));
            log.setThreadName(currentThread.getName());
            log.setSeverity(log.getSeverity()==null? Severity.LOW:log.getSeverity());
            put(logTrackSet, log);
        }
    }

    public void appendLog(){

        try {
            Set<Log> logTrackSetCopy=DeepCopyUtil.deepCopy(logTrackSet);
           put(logProcessingQueue,logTrackSet);
           flushProcessingQueue();
           executorService.submit(()->{
               try {
                   fileStore.appendLog(logProcessingQueue.peek());
                   logProcessingQueue.remove();
               } catch (TimeoutException e) {
                   throw new RuntimeException(e);
               }
           });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void flushProcessingQueue(){
        logProcessingQueue.clear();

    }

    private  <T> void put(Collection<T> collection, T item){
        collection.add(item);

    }

    private  void deleteLogs(){
        
    }

}
