package idm.internet.download.manager.userscript;

import i.f30;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Resource {
    private String binaryData;
    private String content;
    private String contentType;
    private transient boolean fromDownload;
    private boolean hashMismatch;
    private String hashRequirement;
    private long id;
    private String md5Hash;
    private String name;
    private int order;
    private String sha1Hash;
    private String sha256Hash;
    private String sha384Hash;
    private String sha512Hash;
    private String type;
    private String url;

    public Resource() {
    }

    public Resource(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this(j, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, false, "");
    }

    public Resource(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z) {
        this(j, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, z, "");
    }

    public Resource(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11) {
        this.id = j;
        this.type = str;
        this.name = str2;
        this.url = str3;
        this.content = str4;
        this.contentType = str5;
        this.sha256Hash = str6;
        this.md5Hash = str7;
        this.sha1Hash = str8;
        this.sha384Hash = str9;
        this.sha512Hash = str10;
        this.hashMismatch = z;
        this.hashRequirement = str11;
    }

    public String getBinaryData() {
        return this.binaryData;
    }

    public String getContent() {
        return this.content;
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getHashRequirement() {
        return this.hashRequirement;
    }

    public long getId() {
        return this.id;
    }

    public String getMd5Hash() {
        return this.md5Hash;
    }

    public String getName() {
        return this.name;
    }

    public int getOrder() {
        return this.order;
    }

    public String getSha1Hash() {
        return this.sha1Hash;
    }

    public String getSha256Hash() {
        return this.sha256Hash;
    }

    public String getSha384Hash() {
        return this.sha384Hash;
    }

    public String getSha512Hash() {
        return this.sha512Hash;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isFromDownload() {
        return this.fromDownload;
    }

    public boolean isHashMismatch() {
        return this.hashMismatch;
    }

    public boolean isRequire() {
        return UserScript.RESOURCE_TYPE_REQUIRE.equals(this.type);
    }

    public boolean isResource() {
        return UserScript.RESOURCE_TYPE_RESOURCE.equals(this.type);
    }

    public boolean isTextContent() {
        String str = this.contentType;
        if (str == null) {
            return true;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.startsWith("text/") || lowerCase.contains("javascript") || lowerCase.contains("json") || lowerCase.contains("xml") || lowerCase.contains("css") || lowerCase.contains("html") || lowerCase.contains("svg") || lowerCase.equals("application/x-httpd-php");
    }

    public void setBinaryData(String str) {
        this.binaryData = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public void setFromDownload(boolean z) {
        this.fromDownload = z;
    }

    public void setHashMismatch(boolean z) {
        this.hashMismatch = z;
    }

    public void setHashRequirement(String str) {
        this.hashRequirement = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setMd5Hash(String str) {
        this.md5Hash = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrder(int i2) {
        this.order = i2;
    }

    public void setSha1Hash(String str) {
        this.sha1Hash = str;
    }

    public void setSha256Hash(String str) {
        this.sha256Hash = str;
    }

    public void setSha384Hash(String str) {
        this.sha384Hash = str;
    }

    public void setSha512Hash(String str) {
        this.sha512Hash = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Resource{id=");
        sb.append(this.id);
        sb.append(", type='");
        sb.append(this.type);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', url='");
        sb.append(this.url);
        sb.append("', sha256Hash='");
        sb.append(this.sha256Hash);
        sb.append("', hashRequirement='");
        sb.append(this.hashRequirement);
        sb.append("', hashMismatch=");
        sb.append(this.hashMismatch);
        sb.append(", order=");
        return f30.m5297(sb, this.order, '}');
    }
}
