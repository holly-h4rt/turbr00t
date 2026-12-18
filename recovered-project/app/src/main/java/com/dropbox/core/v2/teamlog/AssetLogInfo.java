package com.dropbox.core.v2.teamlog;

import acr.browser.lightning.view.BookmarksWriter;
import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.FileLogInfo;
import com.dropbox.core.v2.teamlog.FolderLogInfo;
import com.dropbox.core.v2.teamlog.PaperDocumentLogInfo;
import com.dropbox.core.v2.teamlog.PaperFolderLogInfo;
import com.dropbox.core.v2.teamlog.ShowcaseDocumentLogInfo;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class AssetLogInfo {
    public static final AssetLogInfo OTHER = new AssetLogInfo().withTag(Tag.OTHER);
    private Tag _tag;
    private FileLogInfo fileValue;
    private FolderLogInfo folderValue;
    private PaperDocumentLogInfo paperDocumentValue;
    private PaperFolderLogInfo paperFolderValue;
    private ShowcaseDocumentLogInfo showcaseDocumentValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.AssetLogInfo$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$AssetLogInfo$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$AssetLogInfo$Tag = iArr;
            try {
                iArr[Tag.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AssetLogInfo$Tag[Tag.FOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AssetLogInfo$Tag[Tag.PAPER_DOCUMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AssetLogInfo$Tag[Tag.PAPER_FOLDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AssetLogInfo$Tag[Tag.SHOWCASE_DOCUMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AssetLogInfo$Tag[Tag.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<AssetLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AssetLogInfo deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                hb1.m5791("Required field missing: .tag", f61Var);
                return null;
            }
            AssetLogInfo file = "file".equals(readTag) ? AssetLogInfo.file(FileLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : BookmarksWriter.FOLDER.equals(readTag) ? AssetLogInfo.folder(FolderLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "paper_document".equals(readTag) ? AssetLogInfo.paperDocument(PaperDocumentLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "paper_folder".equals(readTag) ? AssetLogInfo.paperFolder(PaperFolderLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "showcase_document".equals(readTag) ? AssetLogInfo.showcaseDocument(ShowcaseDocumentLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : AssetLogInfo.OTHER;
            if (z) {
                return file;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return file;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AssetLogInfo assetLogInfo, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AssetLogInfo$Tag[assetLogInfo.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("file", w51Var);
                FileLogInfo.Serializer.INSTANCE.serialize(assetLogInfo.fileValue, w51Var, true);
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag(BookmarksWriter.FOLDER, w51Var);
                FolderLogInfo.Serializer.INSTANCE.serialize(assetLogInfo.folderValue, w51Var, true);
            } else if (i2 == 3) {
                w51Var.mo5816();
                writeTag("paper_document", w51Var);
                PaperDocumentLogInfo.Serializer.INSTANCE.serialize(assetLogInfo.paperDocumentValue, w51Var, true);
            } else if (i2 == 4) {
                w51Var.mo5816();
                writeTag("paper_folder", w51Var);
                PaperFolderLogInfo.Serializer.INSTANCE.serialize(assetLogInfo.paperFolderValue, w51Var, true);
            } else if (i2 != 5) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("showcase_document", w51Var);
                ShowcaseDocumentLogInfo.Serializer.INSTANCE.serialize(assetLogInfo.showcaseDocumentValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        FILE,
        FOLDER,
        PAPER_DOCUMENT,
        PAPER_FOLDER,
        SHOWCASE_DOCUMENT,
        OTHER
    }

    private AssetLogInfo() {
    }

    public static AssetLogInfo file(FileLogInfo fileLogInfo) {
        if (fileLogInfo != null) {
            return new AssetLogInfo().withTagAndFile(Tag.FILE, fileLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AssetLogInfo folder(FolderLogInfo folderLogInfo) {
        if (folderLogInfo != null) {
            return new AssetLogInfo().withTagAndFolder(Tag.FOLDER, folderLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AssetLogInfo paperDocument(PaperDocumentLogInfo paperDocumentLogInfo) {
        if (paperDocumentLogInfo != null) {
            return new AssetLogInfo().withTagAndPaperDocument(Tag.PAPER_DOCUMENT, paperDocumentLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AssetLogInfo paperFolder(PaperFolderLogInfo paperFolderLogInfo) {
        if (paperFolderLogInfo != null) {
            return new AssetLogInfo().withTagAndPaperFolder(Tag.PAPER_FOLDER, paperFolderLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AssetLogInfo showcaseDocument(ShowcaseDocumentLogInfo showcaseDocumentLogInfo) {
        if (showcaseDocumentLogInfo != null) {
            return new AssetLogInfo().withTagAndShowcaseDocument(Tag.SHOWCASE_DOCUMENT, showcaseDocumentLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    private AssetLogInfo withTag(Tag tag) {
        AssetLogInfo assetLogInfo = new AssetLogInfo();
        assetLogInfo._tag = tag;
        return assetLogInfo;
    }

    private AssetLogInfo withTagAndFile(Tag tag, FileLogInfo fileLogInfo) {
        AssetLogInfo assetLogInfo = new AssetLogInfo();
        assetLogInfo._tag = tag;
        assetLogInfo.fileValue = fileLogInfo;
        return assetLogInfo;
    }

    private AssetLogInfo withTagAndFolder(Tag tag, FolderLogInfo folderLogInfo) {
        AssetLogInfo assetLogInfo = new AssetLogInfo();
        assetLogInfo._tag = tag;
        assetLogInfo.folderValue = folderLogInfo;
        return assetLogInfo;
    }

    private AssetLogInfo withTagAndPaperDocument(Tag tag, PaperDocumentLogInfo paperDocumentLogInfo) {
        AssetLogInfo assetLogInfo = new AssetLogInfo();
        assetLogInfo._tag = tag;
        assetLogInfo.paperDocumentValue = paperDocumentLogInfo;
        return assetLogInfo;
    }

    private AssetLogInfo withTagAndPaperFolder(Tag tag, PaperFolderLogInfo paperFolderLogInfo) {
        AssetLogInfo assetLogInfo = new AssetLogInfo();
        assetLogInfo._tag = tag;
        assetLogInfo.paperFolderValue = paperFolderLogInfo;
        return assetLogInfo;
    }

    private AssetLogInfo withTagAndShowcaseDocument(Tag tag, ShowcaseDocumentLogInfo showcaseDocumentLogInfo) {
        AssetLogInfo assetLogInfo = new AssetLogInfo();
        assetLogInfo._tag = tag;
        assetLogInfo.showcaseDocumentValue = showcaseDocumentLogInfo;
        return assetLogInfo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof AssetLogInfo)) {
            AssetLogInfo assetLogInfo = (AssetLogInfo) obj;
            Tag tag = this._tag;
            if (tag == assetLogInfo._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AssetLogInfo$Tag[tag.ordinal()]) {
                    case 1:
                        FileLogInfo fileLogInfo = this.fileValue;
                        FileLogInfo fileLogInfo2 = assetLogInfo.fileValue;
                        if (fileLogInfo == fileLogInfo2 || fileLogInfo.equals(fileLogInfo2)) {
                            return true;
                        }
                        break;
                    case 2:
                        FolderLogInfo folderLogInfo = this.folderValue;
                        FolderLogInfo folderLogInfo2 = assetLogInfo.folderValue;
                        if (folderLogInfo == folderLogInfo2 || folderLogInfo.equals(folderLogInfo2)) {
                            return true;
                        }
                        break;
                    case 3:
                        PaperDocumentLogInfo paperDocumentLogInfo = this.paperDocumentValue;
                        PaperDocumentLogInfo paperDocumentLogInfo2 = assetLogInfo.paperDocumentValue;
                        if (paperDocumentLogInfo == paperDocumentLogInfo2 || paperDocumentLogInfo.equals(paperDocumentLogInfo2)) {
                            return true;
                        }
                        break;
                    case 4:
                        PaperFolderLogInfo paperFolderLogInfo = this.paperFolderValue;
                        PaperFolderLogInfo paperFolderLogInfo2 = assetLogInfo.paperFolderValue;
                        if (paperFolderLogInfo == paperFolderLogInfo2 || paperFolderLogInfo.equals(paperFolderLogInfo2)) {
                            return true;
                        }
                        break;
                    case 5:
                        ShowcaseDocumentLogInfo showcaseDocumentLogInfo = this.showcaseDocumentValue;
                        ShowcaseDocumentLogInfo showcaseDocumentLogInfo2 = assetLogInfo.showcaseDocumentValue;
                        if (showcaseDocumentLogInfo == showcaseDocumentLogInfo2 || showcaseDocumentLogInfo.equals(showcaseDocumentLogInfo2)) {
                            return true;
                        }
                        break;
                    case 6:
                        return true;
                }
            }
        }
        return false;
    }

    public FileLogInfo getFileValue() {
        Tag tag = this._tag;
        if (tag == Tag.FILE) {
            return this.fileValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FILE, but was Tag.");
        return null;
    }

    public FolderLogInfo getFolderValue() {
        Tag tag = this._tag;
        if (tag == Tag.FOLDER) {
            return this.folderValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FOLDER, but was Tag.");
        return null;
    }

    public PaperDocumentLogInfo getPaperDocumentValue() {
        Tag tag = this._tag;
        if (tag == Tag.PAPER_DOCUMENT) {
            return this.paperDocumentValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PAPER_DOCUMENT, but was Tag.");
        return null;
    }

    public PaperFolderLogInfo getPaperFolderValue() {
        Tag tag = this._tag;
        if (tag == Tag.PAPER_FOLDER) {
            return this.paperFolderValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PAPER_FOLDER, but was Tag.");
        return null;
    }

    public ShowcaseDocumentLogInfo getShowcaseDocumentValue() {
        Tag tag = this._tag;
        if (tag == Tag.SHOWCASE_DOCUMENT) {
            return this.showcaseDocumentValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SHOWCASE_DOCUMENT, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.fileValue, this.folderValue, this.paperDocumentValue, this.paperFolderValue, this.showcaseDocumentValue});
    }

    public boolean isFile() {
        return this._tag == Tag.FILE;
    }

    public boolean isFolder() {
        return this._tag == Tag.FOLDER;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPaperDocument() {
        return this._tag == Tag.PAPER_DOCUMENT;
    }

    public boolean isPaperFolder() {
        return this._tag == Tag.PAPER_FOLDER;
    }

    public boolean isShowcaseDocument() {
        return this._tag == Tag.SHOWCASE_DOCUMENT;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
