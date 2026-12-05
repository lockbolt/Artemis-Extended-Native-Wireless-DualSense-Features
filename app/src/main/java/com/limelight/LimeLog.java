package com.limelight;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.FileHandler;
import java.util.logging.Logger;

public class LimeLog {
    private static final Logger LOGGER = Logger.getLogger(LimeLog.class.getName());
    private static final int MAX_CONTROLLER_DIAGNOSTICS = 200;
    private static final Deque<String> CONTROLLER_DIAGNOSTICS = new ArrayDeque<>();

    public static void info(String msg) {
        LOGGER.info(msg);
    }
    
    public static void warning(String msg) {
        LOGGER.warning(msg);
    }
    
    public static void severe(String msg) {
        LOGGER.severe(msg);
    }

    public static void controllerInfo(String msg) {
        recordControllerDiagnostic("INFO", msg);
        LOGGER.info("[CONTROLLER] " + msg);
    }

    public static void controllerWarning(String msg) {
        recordControllerDiagnostic("WARNING", msg);
        LOGGER.warning("[CONTROLLER] " + msg);
    }

    private static void recordControllerDiagnostic(String level, String msg) {
        synchronized (CONTROLLER_DIAGNOSTICS) {
            while (CONTROLLER_DIAGNOSTICS.size() >= MAX_CONTROLLER_DIAGNOSTICS) {
                CONTROLLER_DIAGNOSTICS.removeFirst();
            }
            CONTROLLER_DIAGNOSTICS.addLast(System.currentTimeMillis() + " " + level + " " + msg);
        }
    }

    public static String getControllerDiagnostics() {
        synchronized (CONTROLLER_DIAGNOSTICS) {
            StringBuilder diagnostics = new StringBuilder();
            for (String entry : CONTROLLER_DIAGNOSTICS) {
                diagnostics.append(entry).append('\n');
            }
            return diagnostics.toString();
        }
    }
    
    public static void setFileHandler(String fileName) throws IOException {
        LOGGER.addHandler(new FileHandler(fileName));
    }
}
