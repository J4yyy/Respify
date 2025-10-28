package de.bitbright.respify;

public enum TimeStampFormat {
    DMY("dd.MM.yyyy"),
    MDY("MM.dd.yyyy"),
    YMD("yyyy.MM.dd");

    public final String format;

    TimeStampFormat(String format) {
        this.format = format;
    }
}