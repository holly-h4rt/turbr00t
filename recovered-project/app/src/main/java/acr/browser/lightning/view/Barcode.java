package acr.browser.lightning.view;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class Barcode {
    public static final int ALL_FORMATS = 0;
    public static final int AZTEC = 4096;
    public static final int CALENDAR_EVENT = 11;
    public static final int CODABAR = 8;
    public static final int CODE_128 = 1;
    public static final int CODE_39 = 2;
    public static final int CODE_93 = 4;
    public static final int CONTACT_INFO = 1;
    public static final int DATA_MATRIX = 16;
    public static final int DRIVER_LICENSE = 12;
    public static final int EAN_13 = 32;
    public static final int EAN_8 = 64;
    public static final int EMAIL = 2;
    public static final int GEO = 10;
    public static final int ISBN = 3;
    public static final int ITF = 128;
    public static final int PDF417 = 2048;
    public static final int PHONE = 4;
    public static final int PRODUCT = 5;
    public static final int QR_CODE = 256;
    public static final int SMS = 6;
    public static final int TEXT = 7;
    public static final int UPC_A = 512;
    public static final int UPC_E = 1024;
    public static final int URL = 8;
    public static final int WIFI = 9;
    public CalendarEvent calendarEvent;
    public ContactInfo contactInfo;
    public String displayValue;
    public DriverLicense driverLicense;
    public Email email;
    public int format;
    public GeoPoint geoPoint;
    public Phone phone;
    public String rawValue;
    public Sms sms;
    public UrlBookmark url;
    public int valueFormat;
    public WiFi wifi;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Address {
        public static final int HOME = 2;
        public static final int UNKNOWN = 0;
        public static final int WORK = 1;
        public String[] addressLines;
        public int type;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class CalendarDateTime {
        public int day;
        public int hours;
        public boolean isUtc;
        public int minutes;
        public int month;
        public String rawValue;
        public int seconds;
        public int year;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class CalendarEvent {
        public String description;
        public CalendarDateTime end;
        public String location;
        public String organizer;
        public CalendarDateTime start;
        public String status;
        public String summary;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class ContactInfo {
        public Address[] addresses;
        public Email[] emails;
        public PersonName name;
        public String organization;
        public Phone[] phones;
        public String title;
        public String[] urls;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class DriverLicense {
        public String addressCity;
        public String addressState;
        public String addressStreet;
        public String addressZip;
        public String birthDate;
        public String documentType;
        public String expiryDate;
        public String firstName;
        public String gender;
        public String issueDate;
        public String issuingCountry;
        public String lastName;
        public String licenseNumber;
        public String middleName;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Email {
        public static final int HOME = 2;
        public static final int UNKNOWN = 0;
        public static final int WORK = 1;
        public String address;
        public String body;
        public String subject;
        public int type;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class GeoPoint {
        public double lat;
        public double lng;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class PersonName {
        public String first;
        public String formattedName;
        public String last;
        public String middle;
        public String prefix;
        public String pronunciation;
        public String suffix;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Phone {
        public static final int FAX = 3;
        public static final int HOME = 2;
        public static final int MOBILE = 4;
        public static final int UNKNOWN = 0;
        public static final int WORK = 1;
        public String number;
        public int type;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Sms {
        public String message;
        public String phoneNumber;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class UrlBookmark {
        public String title;
        public String url;
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class WiFi {
        public static final int OPEN = 1;
        public static final int WEP = 3;
        public static final int WPA = 2;
        public int encryptionType;
        public String password;
        public String ssid;
    }
}
