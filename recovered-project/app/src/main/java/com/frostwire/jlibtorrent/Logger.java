package com.frostwire.jlibtorrent;

import java.util.logging.Level;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Logger {
    private final java.util.logging.Logger jul;
    private final String name;

    public Logger(java.util.logging.Logger logger) {
        this.jul = logger;
        this.name = logger.getName();
    }

    public static Logger getLogger(Class<?> cls) {
        return new Logger(java.util.logging.Logger.getLogger(cls.getName()));
    }

    public void debug(String str) {
        java.util.logging.Logger logger = this.jul;
        Level level = Level.INFO;
        logger.getClass();
    }

    public void debug(String str, Throwable th) {
        java.util.logging.Logger logger = this.jul;
        Level level = Level.INFO;
        logger.getClass();
    }

    public void error(String str) {
        java.util.logging.Logger logger = this.jul;
        Level level = Level.INFO;
        logger.getClass();
    }

    public void error(String str, Throwable th) {
        java.util.logging.Logger logger = this.jul;
        Level level = Level.INFO;
        logger.getClass();
    }

    public void info(String str) {
        java.util.logging.Logger logger = this.jul;
        Level level = Level.INFO;
        logger.getClass();
    }

    public void info(String str, Throwable th) {
        java.util.logging.Logger logger = this.jul;
        Level level = Level.INFO;
        logger.getClass();
    }

    public void warn(String str) {
        java.util.logging.Logger logger = this.jul;
        Level level = Level.INFO;
        logger.getClass();
    }

    public void warn(String str, Throwable th) {
        java.util.logging.Logger logger = this.jul;
        Level level = Level.INFO;
        logger.getClass();
    }
}
