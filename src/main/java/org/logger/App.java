package org.logger;

import org.logger.pojo.Log;
import org.logger.service.Logger;

import java.util.Scanner;

public class App
{
    public static void main( String[] args )
    {
        Logger logger = Logger.getInstance();

        logger.addLog(new Log("Starting from here"));
        logger.addLog(new Log("Read data from DB"));
        logger.addLog(new Log("got exception"));
        logger.addLog(new Log("done"));

        logger.appendLog();


    }
}
