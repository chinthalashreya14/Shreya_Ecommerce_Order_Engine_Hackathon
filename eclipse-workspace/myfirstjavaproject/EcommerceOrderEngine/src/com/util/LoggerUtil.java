
package com.util;

import java.time.LocalDateTime;

public class LoggerUtil {
    public static void log(String msg) {
        System.out.println("[" + LocalDateTime.now() + "] " + msg);
    }
}
