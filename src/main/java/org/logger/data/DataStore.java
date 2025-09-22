package org.logger.data;

import org.logger.pojo.Log;

import java.util.Collection;
import java.util.concurrent.TimeoutException;

public interface DataStore {

    void addLog(Log log);
     void appendLog(Collection<Log> logs) throws TimeoutException;
}
