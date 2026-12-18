package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.DbxDownloader;
import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.v2.DbxRawClientV2;
import com.dropbox.core.v2.async.PollArg;
import com.dropbox.core.v2.async.PollError;
import com.dropbox.core.v2.async.PollErrorException;
import com.dropbox.core.v2.fileproperties.AddPropertiesArg;
import com.dropbox.core.v2.fileproperties.AddPropertiesError;
import com.dropbox.core.v2.fileproperties.AddPropertiesErrorException;
import com.dropbox.core.v2.fileproperties.GetTemplateArg;
import com.dropbox.core.v2.fileproperties.GetTemplateResult;
import com.dropbox.core.v2.fileproperties.InvalidPropertyGroupError;
import com.dropbox.core.v2.fileproperties.InvalidPropertyGroupErrorException;
import com.dropbox.core.v2.fileproperties.ListTemplateResult;
import com.dropbox.core.v2.fileproperties.OverwritePropertyGroupArg;
import com.dropbox.core.v2.fileproperties.PropertyGroup;
import com.dropbox.core.v2.fileproperties.PropertyGroupUpdate;
import com.dropbox.core.v2.fileproperties.RemovePropertiesArg;
import com.dropbox.core.v2.fileproperties.RemovePropertiesError;
import com.dropbox.core.v2.fileproperties.RemovePropertiesErrorException;
import com.dropbox.core.v2.fileproperties.TemplateError;
import com.dropbox.core.v2.fileproperties.TemplateErrorException;
import com.dropbox.core.v2.fileproperties.UpdatePropertiesArg;
import com.dropbox.core.v2.fileproperties.UpdatePropertiesError;
import com.dropbox.core.v2.fileproperties.UpdatePropertiesErrorException;
import com.dropbox.core.v2.files.AddTagArg;
import com.dropbox.core.v2.files.AddTagError;
import com.dropbox.core.v2.files.AlphaGetMetadataArg;
import com.dropbox.core.v2.files.AlphaGetMetadataError;
import com.dropbox.core.v2.files.BaseTagError;
import com.dropbox.core.v2.files.CreateFolderArg;
import com.dropbox.core.v2.files.CreateFolderBatchArg;
import com.dropbox.core.v2.files.CreateFolderBatchJobStatus;
import com.dropbox.core.v2.files.CreateFolderBatchLaunch;
import com.dropbox.core.v2.files.CreateFolderError;
import com.dropbox.core.v2.files.CreateFolderResult;
import com.dropbox.core.v2.files.DeleteArg;
import com.dropbox.core.v2.files.DeleteBatchArg;
import com.dropbox.core.v2.files.DeleteBatchJobStatus;
import com.dropbox.core.v2.files.DeleteBatchLaunch;
import com.dropbox.core.v2.files.DeleteError;
import com.dropbox.core.v2.files.DeleteResult;
import com.dropbox.core.v2.files.DownloadArg;
import com.dropbox.core.v2.files.DownloadError;
import com.dropbox.core.v2.files.DownloadZipArg;
import com.dropbox.core.v2.files.DownloadZipError;
import com.dropbox.core.v2.files.DownloadZipResult;
import com.dropbox.core.v2.files.ExportArg;
import com.dropbox.core.v2.files.ExportError;
import com.dropbox.core.v2.files.ExportResult;
import com.dropbox.core.v2.files.FileMetadata;
import com.dropbox.core.v2.files.FolderMetadata;
import com.dropbox.core.v2.files.GetCopyReferenceArg;
import com.dropbox.core.v2.files.GetCopyReferenceError;
import com.dropbox.core.v2.files.GetCopyReferenceResult;
import com.dropbox.core.v2.files.GetMetadataArg;
import com.dropbox.core.v2.files.GetMetadataError;
import com.dropbox.core.v2.files.GetTagsArg;
import com.dropbox.core.v2.files.GetTagsResult;
import com.dropbox.core.v2.files.GetTemporaryLinkArg;
import com.dropbox.core.v2.files.GetTemporaryLinkError;
import com.dropbox.core.v2.files.GetTemporaryLinkResult;
import com.dropbox.core.v2.files.GetTemporaryUploadLinkArg;
import com.dropbox.core.v2.files.GetTemporaryUploadLinkResult;
import com.dropbox.core.v2.files.GetThumbnailBatchArg;
import com.dropbox.core.v2.files.GetThumbnailBatchError;
import com.dropbox.core.v2.files.GetThumbnailBatchResult;
import com.dropbox.core.v2.files.ListFolderArg;
import com.dropbox.core.v2.files.ListFolderContinueArg;
import com.dropbox.core.v2.files.ListFolderContinueError;
import com.dropbox.core.v2.files.ListFolderError;
import com.dropbox.core.v2.files.ListFolderGetLatestCursorResult;
import com.dropbox.core.v2.files.ListFolderLongpollArg;
import com.dropbox.core.v2.files.ListFolderLongpollError;
import com.dropbox.core.v2.files.ListFolderLongpollResult;
import com.dropbox.core.v2.files.ListFolderResult;
import com.dropbox.core.v2.files.ListRevisionsArg;
import com.dropbox.core.v2.files.ListRevisionsError;
import com.dropbox.core.v2.files.ListRevisionsResult;
import com.dropbox.core.v2.files.LockFileBatchArg;
import com.dropbox.core.v2.files.LockFileBatchResult;
import com.dropbox.core.v2.files.LockFileError;
import com.dropbox.core.v2.files.Metadata;
import com.dropbox.core.v2.files.MoveBatchArg;
import com.dropbox.core.v2.files.PaperCreateArg;
import com.dropbox.core.v2.files.PaperUpdateArg;
import com.dropbox.core.v2.files.PreviewArg;
import com.dropbox.core.v2.files.PreviewError;
import com.dropbox.core.v2.files.PreviewResult;
import com.dropbox.core.v2.files.RelocationArg;
import com.dropbox.core.v2.files.RelocationBatchArg;
import com.dropbox.core.v2.files.RelocationBatchArgBase;
import com.dropbox.core.v2.files.RelocationBatchJobStatus;
import com.dropbox.core.v2.files.RelocationBatchLaunch;
import com.dropbox.core.v2.files.RelocationBatchV2JobStatus;
import com.dropbox.core.v2.files.RelocationBatchV2Launch;
import com.dropbox.core.v2.files.RelocationError;
import com.dropbox.core.v2.files.RelocationResult;
import com.dropbox.core.v2.files.RemoveTagArg;
import com.dropbox.core.v2.files.RemoveTagError;
import com.dropbox.core.v2.files.RestoreArg;
import com.dropbox.core.v2.files.RestoreError;
import com.dropbox.core.v2.files.SaveCopyReferenceArg;
import com.dropbox.core.v2.files.SaveCopyReferenceError;
import com.dropbox.core.v2.files.SaveCopyReferenceResult;
import com.dropbox.core.v2.files.SaveUrlArg;
import com.dropbox.core.v2.files.SaveUrlError;
import com.dropbox.core.v2.files.SaveUrlJobStatus;
import com.dropbox.core.v2.files.SaveUrlResult;
import com.dropbox.core.v2.files.SearchArg;
import com.dropbox.core.v2.files.SearchError;
import com.dropbox.core.v2.files.SearchResult;
import com.dropbox.core.v2.files.SearchV2Arg;
import com.dropbox.core.v2.files.SearchV2ContinueArg;
import com.dropbox.core.v2.files.SearchV2Result;
import com.dropbox.core.v2.files.ThumbnailArg;
import com.dropbox.core.v2.files.ThumbnailError;
import com.dropbox.core.v2.files.ThumbnailV2Arg;
import com.dropbox.core.v2.files.ThumbnailV2Error;
import com.dropbox.core.v2.files.UnlockFileBatchArg;
import com.dropbox.core.v2.files.UploadArg;
import com.dropbox.core.v2.files.UploadSessionAppendArg;
import com.dropbox.core.v2.files.UploadSessionCursor;
import com.dropbox.core.v2.files.UploadSessionFinishArg;
import com.dropbox.core.v2.files.UploadSessionFinishBatchArg;
import com.dropbox.core.v2.files.UploadSessionFinishBatchJobStatus;
import com.dropbox.core.v2.files.UploadSessionFinishBatchLaunch;
import com.dropbox.core.v2.files.UploadSessionFinishBatchResult;
import com.dropbox.core.v2.files.UploadSessionStartArg;
import com.dropbox.core.v2.files.UploadSessionStartBatchArg;
import com.dropbox.core.v2.files.UploadSessionStartBatchResult;
import i.ab2;
import i.jk;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxUserFilesRequests {
    private final DbxRawClientV2 client;

    public DbxUserFilesRequests(DbxRawClientV2 dbxRawClientV2) {
        this.client = dbxRawClientV2;
    }

    public Metadata alphaGetMetadata(AlphaGetMetadataArg alphaGetMetadataArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (Metadata) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/alpha/get_metadata", alphaGetMetadataArg, false, AlphaGetMetadataArg.Serializer.INSTANCE, Metadata.Serializer.INSTANCE, AlphaGetMetadataError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new AlphaGetMetadataErrorException("2/files/alpha/get_metadata", e.getRequestId(), e.getUserMessage(), (AlphaGetMetadataError) e.getErrorValue());
        }
    }

    public Metadata alphaGetMetadata(String str) {
        return alphaGetMetadata(new AlphaGetMetadataArg(str));
    }

    public AlphaGetMetadataBuilder alphaGetMetadataBuilder(String str) {
        return new AlphaGetMetadataBuilder(this, AlphaGetMetadataArg.newBuilder(str));
    }

    public AlphaUploadUploader alphaUpload(UploadArg uploadArg) {
        DbxRawClientV2 dbxRawClientV2 = this.client;
        return new AlphaUploadUploader(dbxRawClientV2.uploadStyle(dbxRawClientV2.getHost().getContent(), "2/files/alpha/upload", uploadArg, false, UploadArg.Serializer.INSTANCE), this.client.getUserId());
    }

    public AlphaUploadUploader alphaUpload(String str) {
        return alphaUpload(new UploadArg(str));
    }

    public AlphaUploadBuilder alphaUploadBuilder(String str) {
        return new AlphaUploadBuilder(this, UploadArg.newBuilder(str));
    }

    public Metadata copy(RelocationArg relocationArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (Metadata) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/copy", relocationArg, false, RelocationArg.Serializer.INSTANCE, Metadata.Serializer.INSTANCE, RelocationError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new RelocationErrorException("2/files/copy", e.getRequestId(), e.getUserMessage(), (RelocationError) e.getErrorValue());
        }
    }

    public Metadata copy(String str, String str2) {
        return copy(new RelocationArg(str, str2));
    }

    public RelocationBatchLaunch copyBatch(RelocationBatchArg relocationBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (RelocationBatchLaunch) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/copy_batch", relocationBatchArg, false, RelocationBatchArg.Serializer.INSTANCE, RelocationBatchLaunch.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"copy_batch\":", e));
        }
    }

    public RelocationBatchLaunch copyBatch(List<RelocationPath> list) {
        return copyBatch(new RelocationBatchArg(list));
    }

    public CopyBatchBuilder copyBatchBuilder(List<RelocationPath> list) {
        return new CopyBatchBuilder(this, RelocationBatchArg.newBuilder(list));
    }

    public RelocationBatchJobStatus copyBatchCheck(PollArg pollArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (RelocationBatchJobStatus) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/copy_batch/check", pollArg, false, PollArg.Serializer.INSTANCE, RelocationBatchJobStatus.Serializer.INSTANCE, PollError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new PollErrorException("2/files/copy_batch/check", e.getRequestId(), e.getUserMessage(), (PollError) e.getErrorValue());
        }
    }

    public RelocationBatchJobStatus copyBatchCheck(String str) {
        return copyBatchCheck(new PollArg(str));
    }

    public RelocationBatchV2JobStatus copyBatchCheckV2(PollArg pollArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (RelocationBatchV2JobStatus) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/copy_batch/check_v2", pollArg, false, PollArg.Serializer.INSTANCE, RelocationBatchV2JobStatus.Serializer.INSTANCE, PollError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new PollErrorException("2/files/copy_batch/check_v2", e.getRequestId(), e.getUserMessage(), (PollError) e.getErrorValue());
        }
    }

    public RelocationBatchV2JobStatus copyBatchCheckV2(String str) {
        return copyBatchCheckV2(new PollArg(str));
    }

    public RelocationBatchV2Launch copyBatchV2(RelocationBatchArgBase relocationBatchArgBase) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (RelocationBatchV2Launch) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/copy_batch_v2", relocationBatchArgBase, false, RelocationBatchArgBase.Serializer.INSTANCE, RelocationBatchV2Launch.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"copy_batch_v2\":", e));
        }
    }

    public RelocationBatchV2Launch copyBatchV2(List<RelocationPath> list) {
        return copyBatchV2(new RelocationBatchArgBase(list));
    }

    public RelocationBatchV2Launch copyBatchV2(List<RelocationPath> list, boolean z) {
        return copyBatchV2(new RelocationBatchArgBase(list, z));
    }

    public CopyBuilder copyBuilder(String str, String str2) {
        return new CopyBuilder(this, RelocationArg.newBuilder(str, str2));
    }

    public GetCopyReferenceResult copyReferenceGet(GetCopyReferenceArg getCopyReferenceArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (GetCopyReferenceResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/copy_reference/get", getCopyReferenceArg, false, GetCopyReferenceArg.Serializer.INSTANCE, GetCopyReferenceResult.Serializer.INSTANCE, GetCopyReferenceError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new GetCopyReferenceErrorException("2/files/copy_reference/get", e.getRequestId(), e.getUserMessage(), (GetCopyReferenceError) e.getErrorValue());
        }
    }

    public GetCopyReferenceResult copyReferenceGet(String str) {
        return copyReferenceGet(new GetCopyReferenceArg(str));
    }

    public SaveCopyReferenceResult copyReferenceSave(SaveCopyReferenceArg saveCopyReferenceArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (SaveCopyReferenceResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/copy_reference/save", saveCopyReferenceArg, false, SaveCopyReferenceArg.Serializer.INSTANCE, SaveCopyReferenceResult.Serializer.INSTANCE, SaveCopyReferenceError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new SaveCopyReferenceErrorException("2/files/copy_reference/save", e.getRequestId(), e.getUserMessage(), (SaveCopyReferenceError) e.getErrorValue());
        }
    }

    public SaveCopyReferenceResult copyReferenceSave(String str, String str2) {
        return copyReferenceSave(new SaveCopyReferenceArg(str, str2));
    }

    public RelocationResult copyV2(RelocationArg relocationArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (RelocationResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/copy_v2", relocationArg, false, RelocationArg.Serializer.INSTANCE, RelocationResult.Serializer.INSTANCE, RelocationError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new RelocationErrorException("2/files/copy_v2", e.getRequestId(), e.getUserMessage(), (RelocationError) e.getErrorValue());
        }
    }

    public RelocationResult copyV2(String str, String str2) {
        return copyV2(new RelocationArg(str, str2));
    }

    public CopyV2Builder copyV2Builder(String str, String str2) {
        return new CopyV2Builder(this, RelocationArg.newBuilder(str, str2));
    }

    public FolderMetadata createFolder(CreateFolderArg createFolderArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (FolderMetadata) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/create_folder", createFolderArg, false, CreateFolderArg.Serializer.INSTANCE, FolderMetadata.Serializer.INSTANCE, CreateFolderError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new CreateFolderErrorException("2/files/create_folder", e.getRequestId(), e.getUserMessage(), (CreateFolderError) e.getErrorValue());
        }
    }

    public FolderMetadata createFolder(String str) {
        return createFolder(new CreateFolderArg(str));
    }

    public FolderMetadata createFolder(String str, boolean z) {
        return createFolder(new CreateFolderArg(str, z));
    }

    public CreateFolderBatchLaunch createFolderBatch(CreateFolderBatchArg createFolderBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (CreateFolderBatchLaunch) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/create_folder_batch", createFolderBatchArg, false, CreateFolderBatchArg.Serializer.INSTANCE, CreateFolderBatchLaunch.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"create_folder_batch\":", e));
        }
    }

    public CreateFolderBatchLaunch createFolderBatch(List<String> list) {
        return createFolderBatch(new CreateFolderBatchArg(list));
    }

    public CreateFolderBatchBuilder createFolderBatchBuilder(List<String> list) {
        return new CreateFolderBatchBuilder(this, CreateFolderBatchArg.newBuilder(list));
    }

    public CreateFolderBatchJobStatus createFolderBatchCheck(PollArg pollArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (CreateFolderBatchJobStatus) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/create_folder_batch/check", pollArg, false, PollArg.Serializer.INSTANCE, CreateFolderBatchJobStatus.Serializer.INSTANCE, PollError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new PollErrorException("2/files/create_folder_batch/check", e.getRequestId(), e.getUserMessage(), (PollError) e.getErrorValue());
        }
    }

    public CreateFolderBatchJobStatus createFolderBatchCheck(String str) {
        return createFolderBatchCheck(new PollArg(str));
    }

    public CreateFolderResult createFolderV2(CreateFolderArg createFolderArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (CreateFolderResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/create_folder_v2", createFolderArg, false, CreateFolderArg.Serializer.INSTANCE, CreateFolderResult.Serializer.INSTANCE, CreateFolderError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new CreateFolderErrorException("2/files/create_folder_v2", e.getRequestId(), e.getUserMessage(), (CreateFolderError) e.getErrorValue());
        }
    }

    public CreateFolderResult createFolderV2(String str) {
        return createFolderV2(new CreateFolderArg(str));
    }

    public CreateFolderResult createFolderV2(String str, boolean z) {
        return createFolderV2(new CreateFolderArg(str, z));
    }

    public Metadata delete(DeleteArg deleteArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (Metadata) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/delete", deleteArg, false, DeleteArg.Serializer.INSTANCE, Metadata.Serializer.INSTANCE, DeleteError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new DeleteErrorException("2/files/delete", e.getRequestId(), e.getUserMessage(), (DeleteError) e.getErrorValue());
        }
    }

    public Metadata delete(String str) {
        return delete(new DeleteArg(str));
    }

    public Metadata delete(String str, String str2) {
        String str3;
        if (str2 != null) {
            if (str2.length() >= 9) {
                str3 = Pattern.matches("[0-9a-f]+", str2) ? "String 'parentRev' is shorter than 9" : "String 'parentRev' does not match pattern";
            }
            jk.m6316(str3);
            return null;
        }
        return delete(new DeleteArg(str, str2));
    }

    public DeleteBatchLaunch deleteBatch(DeleteBatchArg deleteBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (DeleteBatchLaunch) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/delete_batch", deleteBatchArg, false, DeleteBatchArg.Serializer.INSTANCE, DeleteBatchLaunch.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"delete_batch\":", e));
        }
    }

    public DeleteBatchLaunch deleteBatch(List<DeleteArg> list) {
        return deleteBatch(new DeleteBatchArg(list));
    }

    public DeleteBatchJobStatus deleteBatchCheck(PollArg pollArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (DeleteBatchJobStatus) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/delete_batch/check", pollArg, false, PollArg.Serializer.INSTANCE, DeleteBatchJobStatus.Serializer.INSTANCE, PollError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new PollErrorException("2/files/delete_batch/check", e.getRequestId(), e.getUserMessage(), (PollError) e.getErrorValue());
        }
    }

    public DeleteBatchJobStatus deleteBatchCheck(String str) {
        return deleteBatchCheck(new PollArg(str));
    }

    public DeleteResult deleteV2(DeleteArg deleteArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (DeleteResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/delete_v2", deleteArg, false, DeleteArg.Serializer.INSTANCE, DeleteResult.Serializer.INSTANCE, DeleteError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new DeleteErrorException("2/files/delete_v2", e.getRequestId(), e.getUserMessage(), (DeleteError) e.getErrorValue());
        }
    }

    public DeleteResult deleteV2(String str) {
        return deleteV2(new DeleteArg(str));
    }

    public DeleteResult deleteV2(String str, String str2) {
        String str3;
        if (str2 != null) {
            if (str2.length() >= 9) {
                str3 = Pattern.matches("[0-9a-f]+", str2) ? "String 'parentRev' is shorter than 9" : "String 'parentRev' does not match pattern";
            }
            jk.m6316(str3);
            return null;
        }
        return deleteV2(new DeleteArg(str, str2));
    }

    public DbxDownloader<FileMetadata> download(DownloadArg downloadArg, List<HttpRequestor.Header> list) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return dbxRawClientV2.downloadStyle(dbxRawClientV2.getHost().getContent(), "2/files/download", downloadArg, false, list, DownloadArg.Serializer.INSTANCE, FileMetadata.Serializer.INSTANCE, DownloadError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new DownloadErrorException("2/files/download", e.getRequestId(), e.getUserMessage(), (DownloadError) e.getErrorValue());
        }
    }

    public DbxDownloader<FileMetadata> download(String str) {
        return download(new DownloadArg(str), Collections.EMPTY_LIST);
    }

    public DbxDownloader<FileMetadata> download(String str, String str2) {
        String str3;
        if (str2 != null) {
            if (str2.length() >= 9) {
                str3 = Pattern.matches("[0-9a-f]+", str2) ? "String 'rev' is shorter than 9" : "String 'rev' does not match pattern";
            }
            jk.m6316(str3);
            return null;
        }
        return download(new DownloadArg(str, str2), Collections.EMPTY_LIST);
    }

    public DownloadBuilder downloadBuilder(String str) {
        return new DownloadBuilder(this, str);
    }

    public DbxDownloader<DownloadZipResult> downloadZip(DownloadZipArg downloadZipArg, List<HttpRequestor.Header> list) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return dbxRawClientV2.downloadStyle(dbxRawClientV2.getHost().getContent(), "2/files/download_zip", downloadZipArg, false, list, DownloadZipArg.Serializer.INSTANCE, DownloadZipResult.Serializer.INSTANCE, DownloadZipError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new DownloadZipErrorException("2/files/download_zip", e.getRequestId(), e.getUserMessage(), (DownloadZipError) e.getErrorValue());
        }
    }

    public DbxDownloader<DownloadZipResult> downloadZip(String str) {
        return downloadZip(new DownloadZipArg(str), Collections.EMPTY_LIST);
    }

    public DownloadZipBuilder downloadZipBuilder(String str) {
        return new DownloadZipBuilder(this, str);
    }

    public DbxDownloader<ExportResult> export(ExportArg exportArg, List<HttpRequestor.Header> list) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return dbxRawClientV2.downloadStyle(dbxRawClientV2.getHost().getContent(), "2/files/export", exportArg, false, list, ExportArg.Serializer.INSTANCE, ExportResult.Serializer.INSTANCE, ExportError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new ExportErrorException("2/files/export", e.getRequestId(), e.getUserMessage(), (ExportError) e.getErrorValue());
        }
    }

    public DbxDownloader<ExportResult> export(String str) {
        return export(new ExportArg(str), Collections.EMPTY_LIST);
    }

    public DbxDownloader<ExportResult> export(String str, String str2) {
        return export(new ExportArg(str, str2), Collections.EMPTY_LIST);
    }

    public ExportBuilder exportBuilder(String str) {
        return new ExportBuilder(this, str);
    }

    public LockFileBatchResult getFileLockBatch(LockFileBatchArg lockFileBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (LockFileBatchResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/get_file_lock_batch", lockFileBatchArg, false, LockFileBatchArg.Serializer.INSTANCE, LockFileBatchResult.Serializer.INSTANCE, LockFileError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new LockFileErrorException("2/files/get_file_lock_batch", e.getRequestId(), e.getUserMessage(), (LockFileError) e.getErrorValue());
        }
    }

    public LockFileBatchResult getFileLockBatch(List<LockFileArg> list) {
        return getFileLockBatch(new LockFileBatchArg(list));
    }

    public Metadata getMetadata(GetMetadataArg getMetadataArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (Metadata) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/get_metadata", getMetadataArg, false, GetMetadataArg.Serializer.INSTANCE, Metadata.Serializer.INSTANCE, GetMetadataError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new GetMetadataErrorException("2/files/get_metadata", e.getRequestId(), e.getUserMessage(), (GetMetadataError) e.getErrorValue());
        }
    }

    public Metadata getMetadata(String str) {
        return getMetadata(new GetMetadataArg(str));
    }

    public GetMetadataBuilder getMetadataBuilder(String str) {
        return new GetMetadataBuilder(this, GetMetadataArg.newBuilder(str));
    }

    public DbxDownloader<FileMetadata> getPreview(PreviewArg previewArg, List<HttpRequestor.Header> list) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return dbxRawClientV2.downloadStyle(dbxRawClientV2.getHost().getContent(), "2/files/get_preview", previewArg, false, list, PreviewArg.Serializer.INSTANCE, FileMetadata.Serializer.INSTANCE, PreviewError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new PreviewErrorException("2/files/get_preview", e.getRequestId(), e.getUserMessage(), (PreviewError) e.getErrorValue());
        }
    }

    public DbxDownloader<FileMetadata> getPreview(String str) {
        return getPreview(new PreviewArg(str), Collections.EMPTY_LIST);
    }

    public DbxDownloader<FileMetadata> getPreview(String str, String str2) {
        String str3;
        if (str2 != null) {
            if (str2.length() >= 9) {
                str3 = Pattern.matches("[0-9a-f]+", str2) ? "String 'rev' is shorter than 9" : "String 'rev' does not match pattern";
            }
            jk.m6316(str3);
            return null;
        }
        return getPreview(new PreviewArg(str, str2), Collections.EMPTY_LIST);
    }

    public GetPreviewBuilder getPreviewBuilder(String str) {
        return new GetPreviewBuilder(this, str);
    }

    public GetTemporaryLinkResult getTemporaryLink(GetTemporaryLinkArg getTemporaryLinkArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (GetTemporaryLinkResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/get_temporary_link", getTemporaryLinkArg, false, GetTemporaryLinkArg.Serializer.INSTANCE, GetTemporaryLinkResult.Serializer.INSTANCE, GetTemporaryLinkError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new GetTemporaryLinkErrorException("2/files/get_temporary_link", e.getRequestId(), e.getUserMessage(), (GetTemporaryLinkError) e.getErrorValue());
        }
    }

    public GetTemporaryLinkResult getTemporaryLink(String str) {
        return getTemporaryLink(new GetTemporaryLinkArg(str));
    }

    public GetTemporaryUploadLinkResult getTemporaryUploadLink(CommitInfo commitInfo) {
        return getTemporaryUploadLink(new GetTemporaryUploadLinkArg(commitInfo));
    }

    public GetTemporaryUploadLinkResult getTemporaryUploadLink(CommitInfo commitInfo, double d) {
        String str;
        if (d < 60.0d) {
            str = "Number 'duration' is smaller than 60.0";
        } else {
            if (d <= 14400.0d) {
                return getTemporaryUploadLink(new GetTemporaryUploadLinkArg(commitInfo, d));
            }
            str = "Number 'duration' is larger than 14400.0";
        }
        jk.m6316(str);
        return null;
    }

    public GetTemporaryUploadLinkResult getTemporaryUploadLink(GetTemporaryUploadLinkArg getTemporaryUploadLinkArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (GetTemporaryUploadLinkResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/get_temporary_upload_link", getTemporaryUploadLinkArg, false, GetTemporaryUploadLinkArg.Serializer.INSTANCE, GetTemporaryUploadLinkResult.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"get_temporary_upload_link\":", e));
        }
    }

    public DbxDownloader<FileMetadata> getThumbnail(ThumbnailArg thumbnailArg, List<HttpRequestor.Header> list) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return dbxRawClientV2.downloadStyle(dbxRawClientV2.getHost().getContent(), "2/files/get_thumbnail", thumbnailArg, false, list, ThumbnailArg.Serializer.INSTANCE, FileMetadata.Serializer.INSTANCE, ThumbnailError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new ThumbnailErrorException("2/files/get_thumbnail", e.getRequestId(), e.getUserMessage(), (ThumbnailError) e.getErrorValue());
        }
    }

    public DbxDownloader<FileMetadata> getThumbnail(String str) {
        return getThumbnail(new ThumbnailArg(str), Collections.EMPTY_LIST);
    }

    public GetThumbnailBatchResult getThumbnailBatch(GetThumbnailBatchArg getThumbnailBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (GetThumbnailBatchResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getContent(), "2/files/get_thumbnail_batch", getThumbnailBatchArg, false, GetThumbnailBatchArg.Serializer.INSTANCE, GetThumbnailBatchResult.Serializer.INSTANCE, GetThumbnailBatchError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new GetThumbnailBatchErrorException("2/files/get_thumbnail_batch", e.getRequestId(), e.getUserMessage(), (GetThumbnailBatchError) e.getErrorValue());
        }
    }

    public GetThumbnailBatchResult getThumbnailBatch(List<ThumbnailArg> list) {
        return getThumbnailBatch(new GetThumbnailBatchArg(list));
    }

    public GetThumbnailBuilder getThumbnailBuilder(String str) {
        return new GetThumbnailBuilder(this, ThumbnailArg.newBuilder(str));
    }

    public DbxDownloader<PreviewResult> getThumbnailV2(PathOrLink pathOrLink) {
        return getThumbnailV2(new ThumbnailV2Arg(pathOrLink), Collections.EMPTY_LIST);
    }

    public DbxDownloader<PreviewResult> getThumbnailV2(ThumbnailV2Arg thumbnailV2Arg, List<HttpRequestor.Header> list) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return dbxRawClientV2.downloadStyle(dbxRawClientV2.getHost().getContent(), "2/files/get_thumbnail_v2", thumbnailV2Arg, false, list, ThumbnailV2Arg.Serializer.INSTANCE, PreviewResult.Serializer.INSTANCE, ThumbnailV2Error.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new ThumbnailV2ErrorException("2/files/get_thumbnail_v2", e.getRequestId(), e.getUserMessage(), (ThumbnailV2Error) e.getErrorValue());
        }
    }

    public DbxUserGetThumbnailV2Builder getThumbnailV2Builder(PathOrLink pathOrLink) {
        return new DbxUserGetThumbnailV2Builder(this, ThumbnailV2Arg.newBuilder(pathOrLink));
    }

    public ListFolderResult listFolder(ListFolderArg listFolderArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (ListFolderResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/list_folder", listFolderArg, false, ListFolderArg.Serializer.INSTANCE, ListFolderResult.Serializer.INSTANCE, ListFolderError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new ListFolderErrorException("2/files/list_folder", e.getRequestId(), e.getUserMessage(), (ListFolderError) e.getErrorValue());
        }
    }

    public ListFolderResult listFolder(String str) {
        return listFolder(new ListFolderArg(str));
    }

    public DbxUserListFolderBuilder listFolderBuilder(String str) {
        return new DbxUserListFolderBuilder(this, ListFolderArg.newBuilder(str));
    }

    public ListFolderResult listFolderContinue(ListFolderContinueArg listFolderContinueArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (ListFolderResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/list_folder/continue", listFolderContinueArg, false, ListFolderContinueArg.Serializer.INSTANCE, ListFolderResult.Serializer.INSTANCE, ListFolderContinueError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new ListFolderContinueErrorException("2/files/list_folder/continue", e.getRequestId(), e.getUserMessage(), (ListFolderContinueError) e.getErrorValue());
        }
    }

    public ListFolderResult listFolderContinue(String str) {
        return listFolderContinue(new ListFolderContinueArg(str));
    }

    public ListFolderGetLatestCursorResult listFolderGetLatestCursor(ListFolderArg listFolderArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (ListFolderGetLatestCursorResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/list_folder/get_latest_cursor", listFolderArg, false, ListFolderArg.Serializer.INSTANCE, ListFolderGetLatestCursorResult.Serializer.INSTANCE, ListFolderError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new ListFolderErrorException("2/files/list_folder/get_latest_cursor", e.getRequestId(), e.getUserMessage(), (ListFolderError) e.getErrorValue());
        }
    }

    public ListFolderGetLatestCursorResult listFolderGetLatestCursor(String str) {
        return listFolderGetLatestCursor(new ListFolderArg(str));
    }

    public ListFolderGetLatestCursorBuilder listFolderGetLatestCursorBuilder(String str) {
        return new ListFolderGetLatestCursorBuilder(this, ListFolderArg.newBuilder(str));
    }

    public ListFolderLongpollResult listFolderLongpoll(ListFolderLongpollArg listFolderLongpollArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (ListFolderLongpollResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getNotify(), "2/files/list_folder/longpoll", listFolderLongpollArg, true, ListFolderLongpollArg.Serializer.INSTANCE, ListFolderLongpollResult.Serializer.INSTANCE, ListFolderLongpollError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new ListFolderLongpollErrorException("2/files/list_folder/longpoll", e.getRequestId(), e.getUserMessage(), (ListFolderLongpollError) e.getErrorValue());
        }
    }

    public ListFolderLongpollResult listFolderLongpoll(String str) {
        return listFolderLongpoll(new ListFolderLongpollArg(str));
    }

    public ListFolderLongpollResult listFolderLongpoll(String str, long j) {
        String str2;
        if (j < 30) {
            str2 = "Number 'timeout' is smaller than 30L";
        } else {
            if (j <= 480) {
                return listFolderLongpoll(new ListFolderLongpollArg(str, j));
            }
            str2 = "Number 'timeout' is larger than 480L";
        }
        jk.m6316(str2);
        return null;
    }

    public ListRevisionsResult listRevisions(ListRevisionsArg listRevisionsArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (ListRevisionsResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/list_revisions", listRevisionsArg, false, ListRevisionsArg.Serializer.INSTANCE, ListRevisionsResult.Serializer.INSTANCE, ListRevisionsError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new ListRevisionsErrorException("2/files/list_revisions", e.getRequestId(), e.getUserMessage(), (ListRevisionsError) e.getErrorValue());
        }
    }

    public ListRevisionsResult listRevisions(String str) {
        return listRevisions(new ListRevisionsArg(str));
    }

    public ListRevisionsBuilder listRevisionsBuilder(String str) {
        return new ListRevisionsBuilder(this, ListRevisionsArg.newBuilder(str));
    }

    public LockFileBatchResult lockFileBatch(LockFileBatchArg lockFileBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (LockFileBatchResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/lock_file_batch", lockFileBatchArg, false, LockFileBatchArg.Serializer.INSTANCE, LockFileBatchResult.Serializer.INSTANCE, LockFileError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new LockFileErrorException("2/files/lock_file_batch", e.getRequestId(), e.getUserMessage(), (LockFileError) e.getErrorValue());
        }
    }

    public LockFileBatchResult lockFileBatch(List<LockFileArg> list) {
        return lockFileBatch(new LockFileBatchArg(list));
    }

    public Metadata move(RelocationArg relocationArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (Metadata) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/move", relocationArg, false, RelocationArg.Serializer.INSTANCE, Metadata.Serializer.INSTANCE, RelocationError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new RelocationErrorException("2/files/move", e.getRequestId(), e.getUserMessage(), (RelocationError) e.getErrorValue());
        }
    }

    public Metadata move(String str, String str2) {
        return move(new RelocationArg(str, str2));
    }

    public RelocationBatchLaunch moveBatch(RelocationBatchArg relocationBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (RelocationBatchLaunch) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/move_batch", relocationBatchArg, false, RelocationBatchArg.Serializer.INSTANCE, RelocationBatchLaunch.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"move_batch\":", e));
        }
    }

    public RelocationBatchLaunch moveBatch(List<RelocationPath> list) {
        return moveBatch(new RelocationBatchArg(list));
    }

    public MoveBatchBuilder moveBatchBuilder(List<RelocationPath> list) {
        return new MoveBatchBuilder(this, RelocationBatchArg.newBuilder(list));
    }

    public RelocationBatchJobStatus moveBatchCheck(PollArg pollArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (RelocationBatchJobStatus) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/move_batch/check", pollArg, false, PollArg.Serializer.INSTANCE, RelocationBatchJobStatus.Serializer.INSTANCE, PollError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new PollErrorException("2/files/move_batch/check", e.getRequestId(), e.getUserMessage(), (PollError) e.getErrorValue());
        }
    }

    public RelocationBatchJobStatus moveBatchCheck(String str) {
        return moveBatchCheck(new PollArg(str));
    }

    public RelocationBatchV2JobStatus moveBatchCheckV2(PollArg pollArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (RelocationBatchV2JobStatus) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/move_batch/check_v2", pollArg, false, PollArg.Serializer.INSTANCE, RelocationBatchV2JobStatus.Serializer.INSTANCE, PollError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new PollErrorException("2/files/move_batch/check_v2", e.getRequestId(), e.getUserMessage(), (PollError) e.getErrorValue());
        }
    }

    public RelocationBatchV2JobStatus moveBatchCheckV2(String str) {
        return moveBatchCheckV2(new PollArg(str));
    }

    public RelocationBatchV2Launch moveBatchV2(MoveBatchArg moveBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (RelocationBatchV2Launch) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/move_batch_v2", moveBatchArg, false, MoveBatchArg.Serializer.INSTANCE, RelocationBatchV2Launch.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"move_batch_v2\":", e));
        }
    }

    public RelocationBatchV2Launch moveBatchV2(List<RelocationPath> list) {
        return moveBatchV2(new MoveBatchArg(list));
    }

    public MoveBatchV2Builder moveBatchV2Builder(List<RelocationPath> list) {
        return new MoveBatchV2Builder(this, MoveBatchArg.newBuilder(list));
    }

    public MoveBuilder moveBuilder(String str, String str2) {
        return new MoveBuilder(this, RelocationArg.newBuilder(str, str2));
    }

    public RelocationResult moveV2(RelocationArg relocationArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (RelocationResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/move_v2", relocationArg, false, RelocationArg.Serializer.INSTANCE, RelocationResult.Serializer.INSTANCE, RelocationError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new RelocationErrorException("2/files/move_v2", e.getRequestId(), e.getUserMessage(), (RelocationError) e.getErrorValue());
        }
    }

    public RelocationResult moveV2(String str, String str2) {
        return moveV2(new RelocationArg(str, str2));
    }

    public MoveV2Builder moveV2Builder(String str, String str2) {
        return new MoveV2Builder(this, RelocationArg.newBuilder(str, str2));
    }

    public PaperCreateUploader paperCreate(PaperCreateArg paperCreateArg) {
        DbxRawClientV2 dbxRawClientV2 = this.client;
        return new PaperCreateUploader(dbxRawClientV2.uploadStyle(dbxRawClientV2.getHost().getApi(), "2/files/paper/create", paperCreateArg, false, PaperCreateArg.Serializer.INSTANCE), this.client.getUserId());
    }

    public PaperCreateUploader paperCreate(String str, ImportFormat importFormat) {
        return paperCreate(new PaperCreateArg(str, importFormat));
    }

    public PaperUpdateUploader paperUpdate(PaperUpdateArg paperUpdateArg) {
        DbxRawClientV2 dbxRawClientV2 = this.client;
        return new PaperUpdateUploader(dbxRawClientV2.uploadStyle(dbxRawClientV2.getHost().getApi(), "2/files/paper/update", paperUpdateArg, false, PaperUpdateArg.Serializer.INSTANCE), this.client.getUserId());
    }

    public PaperUpdateUploader paperUpdate(String str, ImportFormat importFormat, PaperDocUpdatePolicy paperDocUpdatePolicy) {
        return paperUpdate(new PaperUpdateArg(str, importFormat, paperDocUpdatePolicy));
    }

    public PaperUpdateUploader paperUpdate(String str, ImportFormat importFormat, PaperDocUpdatePolicy paperDocUpdatePolicy, Long l) {
        return paperUpdate(new PaperUpdateArg(str, importFormat, paperDocUpdatePolicy, l));
    }

    public void permanentlyDelete(DeleteArg deleteArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/permanently_delete", deleteArg, false, DeleteArg.Serializer.INSTANCE, StoneSerializers.void_(), DeleteError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new DeleteErrorException("2/files/permanently_delete", e.getRequestId(), e.getUserMessage(), (DeleteError) e.getErrorValue());
        }
    }

    public void permanentlyDelete(String str) {
        permanentlyDelete(new DeleteArg(str));
    }

    public void permanentlyDelete(String str, String str2) {
        String str3;
        if (str2 != null) {
            if (str2.length() >= 9) {
                str3 = Pattern.matches("[0-9a-f]+", str2) ? "String 'parentRev' is shorter than 9" : "String 'parentRev' does not match pattern";
            }
            jk.m6316(str3);
            return;
        }
        permanentlyDelete(new DeleteArg(str, str2));
    }

    public void propertiesAdd(AddPropertiesArg addPropertiesArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/properties/add", addPropertiesArg, false, AddPropertiesArg.Serializer.INSTANCE, StoneSerializers.void_(), AddPropertiesError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new AddPropertiesErrorException("2/files/properties/add", e.getRequestId(), e.getUserMessage(), (AddPropertiesError) e.getErrorValue());
        }
    }

    public void propertiesAdd(String str, List<PropertyGroup> list) {
        propertiesAdd(new AddPropertiesArg(str, list));
    }

    public void propertiesOverwrite(OverwritePropertyGroupArg overwritePropertyGroupArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/properties/overwrite", overwritePropertyGroupArg, false, OverwritePropertyGroupArg.Serializer.INSTANCE, StoneSerializers.void_(), InvalidPropertyGroupError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new InvalidPropertyGroupErrorException("2/files/properties/overwrite", e.getRequestId(), e.getUserMessage(), (InvalidPropertyGroupError) e.getErrorValue());
        }
    }

    public void propertiesOverwrite(String str, List<PropertyGroup> list) {
        propertiesOverwrite(new OverwritePropertyGroupArg(str, list));
    }

    public void propertiesRemove(RemovePropertiesArg removePropertiesArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/properties/remove", removePropertiesArg, false, RemovePropertiesArg.Serializer.INSTANCE, StoneSerializers.void_(), RemovePropertiesError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new RemovePropertiesErrorException("2/files/properties/remove", e.getRequestId(), e.getUserMessage(), (RemovePropertiesError) e.getErrorValue());
        }
    }

    public void propertiesRemove(String str, List<String> list) {
        propertiesRemove(new RemovePropertiesArg(str, list));
    }

    public GetTemplateResult propertiesTemplateGet(GetTemplateArg getTemplateArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (GetTemplateResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/properties/template/get", getTemplateArg, false, GetTemplateArg.Serializer.INSTANCE, GetTemplateResult.Serializer.INSTANCE, TemplateError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new TemplateErrorException("2/files/properties/template/get", e.getRequestId(), e.getUserMessage(), (TemplateError) e.getErrorValue());
        }
    }

    public GetTemplateResult propertiesTemplateGet(String str) {
        return propertiesTemplateGet(new GetTemplateArg(str));
    }

    public ListTemplateResult propertiesTemplateList() {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (ListTemplateResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/properties/template/list", null, false, StoneSerializers.void_(), ListTemplateResult.Serializer.INSTANCE, TemplateError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new TemplateErrorException("2/files/properties/template/list", e.getRequestId(), e.getUserMessage(), (TemplateError) e.getErrorValue());
        }
    }

    public void propertiesUpdate(UpdatePropertiesArg updatePropertiesArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/properties/update", updatePropertiesArg, false, UpdatePropertiesArg.Serializer.INSTANCE, StoneSerializers.void_(), UpdatePropertiesError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new UpdatePropertiesErrorException("2/files/properties/update", e.getRequestId(), e.getUserMessage(), (UpdatePropertiesError) e.getErrorValue());
        }
    }

    public void propertiesUpdate(String str, List<PropertyGroupUpdate> list) {
        propertiesUpdate(new UpdatePropertiesArg(str, list));
    }

    public FileMetadata restore(RestoreArg restoreArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (FileMetadata) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/restore", restoreArg, false, RestoreArg.Serializer.INSTANCE, FileMetadata.Serializer.INSTANCE, RestoreError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new RestoreErrorException("2/files/restore", e.getRequestId(), e.getUserMessage(), (RestoreError) e.getErrorValue());
        }
    }

    public FileMetadata restore(String str, String str2) {
        return restore(new RestoreArg(str, str2));
    }

    public SaveUrlResult saveUrl(SaveUrlArg saveUrlArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (SaveUrlResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/save_url", saveUrlArg, false, SaveUrlArg.Serializer.INSTANCE, SaveUrlResult.Serializer.INSTANCE, SaveUrlError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new SaveUrlErrorException("2/files/save_url", e.getRequestId(), e.getUserMessage(), (SaveUrlError) e.getErrorValue());
        }
    }

    public SaveUrlResult saveUrl(String str, String str2) {
        return saveUrl(new SaveUrlArg(str, str2));
    }

    public SaveUrlJobStatus saveUrlCheckJobStatus(PollArg pollArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (SaveUrlJobStatus) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/save_url/check_job_status", pollArg, false, PollArg.Serializer.INSTANCE, SaveUrlJobStatus.Serializer.INSTANCE, PollError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new PollErrorException("2/files/save_url/check_job_status", e.getRequestId(), e.getUserMessage(), (PollError) e.getErrorValue());
        }
    }

    public SaveUrlJobStatus saveUrlCheckJobStatus(String str) {
        return saveUrlCheckJobStatus(new PollArg(str));
    }

    public SearchResult search(SearchArg searchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (SearchResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/search", searchArg, false, SearchArg.Serializer.INSTANCE, SearchResult.Serializer.INSTANCE, SearchError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new SearchErrorException("2/files/search", e.getRequestId(), e.getUserMessage(), (SearchError) e.getErrorValue());
        }
    }

    public SearchResult search(String str, String str2) {
        return search(new SearchArg(str, str2));
    }

    public SearchBuilder searchBuilder(String str, String str2) {
        return new SearchBuilder(this, SearchArg.newBuilder(str, str2));
    }

    public SearchV2Result searchContinueV2(SearchV2ContinueArg searchV2ContinueArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (SearchV2Result) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/search/continue_v2", searchV2ContinueArg, false, SearchV2ContinueArg.Serializer.INSTANCE, SearchV2Result.Serializer.INSTANCE, SearchError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new SearchErrorException("2/files/search/continue_v2", e.getRequestId(), e.getUserMessage(), (SearchError) e.getErrorValue());
        }
    }

    public SearchV2Result searchContinueV2(String str) {
        return searchContinueV2(new SearchV2ContinueArg(str));
    }

    public SearchV2Result searchV2(SearchV2Arg searchV2Arg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (SearchV2Result) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/search_v2", searchV2Arg, false, SearchV2Arg.Serializer.INSTANCE, SearchV2Result.Serializer.INSTANCE, SearchError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new SearchErrorException("2/files/search_v2", e.getRequestId(), e.getUserMessage(), (SearchError) e.getErrorValue());
        }
    }

    public SearchV2Result searchV2(String str) {
        return searchV2(new SearchV2Arg(str));
    }

    public SearchV2Builder searchV2Builder(String str) {
        return new SearchV2Builder(this, SearchV2Arg.newBuilder(str));
    }

    public void tagsAdd(AddTagArg addTagArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/tags/add", addTagArg, false, AddTagArg.Serializer.INSTANCE, StoneSerializers.void_(), AddTagError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new AddTagErrorException("2/files/tags/add", e.getRequestId(), e.getUserMessage(), (AddTagError) e.getErrorValue());
        }
    }

    public void tagsAdd(String str, String str2) {
        tagsAdd(new AddTagArg(str, str2));
    }

    public GetTagsResult tagsGet(GetTagsArg getTagsArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (GetTagsResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/tags/get", getTagsArg, false, GetTagsArg.Serializer.INSTANCE, GetTagsResult.Serializer.INSTANCE, BaseTagError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new BaseTagErrorException("2/files/tags/get", e.getRequestId(), e.getUserMessage(), (BaseTagError) e.getErrorValue());
        }
    }

    public GetTagsResult tagsGet(List<String> list) {
        return tagsGet(new GetTagsArg(list));
    }

    public void tagsRemove(RemoveTagArg removeTagArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/tags/remove", removeTagArg, false, RemoveTagArg.Serializer.INSTANCE, StoneSerializers.void_(), RemoveTagError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new RemoveTagErrorException("2/files/tags/remove", e.getRequestId(), e.getUserMessage(), (RemoveTagError) e.getErrorValue());
        }
    }

    public void tagsRemove(String str, String str2) {
        tagsRemove(new RemoveTagArg(str, str2));
    }

    public LockFileBatchResult unlockFileBatch(UnlockFileBatchArg unlockFileBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (LockFileBatchResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/unlock_file_batch", unlockFileBatchArg, false, UnlockFileBatchArg.Serializer.INSTANCE, LockFileBatchResult.Serializer.INSTANCE, LockFileError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new LockFileErrorException("2/files/unlock_file_batch", e.getRequestId(), e.getUserMessage(), (LockFileError) e.getErrorValue());
        }
    }

    public LockFileBatchResult unlockFileBatch(List<UnlockFileArg> list) {
        return unlockFileBatch(new UnlockFileBatchArg(list));
    }

    public UploadUploader upload(UploadArg uploadArg) {
        DbxRawClientV2 dbxRawClientV2 = this.client;
        return new UploadUploader(dbxRawClientV2.uploadStyle(dbxRawClientV2.getHost().getContent(), "2/files/upload", uploadArg, false, UploadArg.Serializer.INSTANCE), this.client.getUserId());
    }

    public UploadUploader upload(String str) {
        return upload(new UploadArg(str));
    }

    public UploadBuilder uploadBuilder(String str) {
        return new UploadBuilder(this, UploadArg.newBuilder(str));
    }

    public UploadSessionAppendUploader uploadSessionAppend(UploadSessionCursor uploadSessionCursor) {
        DbxRawClientV2 dbxRawClientV2 = this.client;
        return new UploadSessionAppendUploader(dbxRawClientV2.uploadStyle(dbxRawClientV2.getHost().getContent(), "2/files/upload_session/append", uploadSessionCursor, false, UploadSessionCursor.Serializer.INSTANCE), this.client.getUserId());
    }

    public UploadSessionAppendUploader uploadSessionAppend(String str, long j) {
        return uploadSessionAppend(new UploadSessionCursor(str, j));
    }

    public UploadSessionAppendV2Uploader uploadSessionAppendV2(UploadSessionAppendArg uploadSessionAppendArg) {
        DbxRawClientV2 dbxRawClientV2 = this.client;
        return new UploadSessionAppendV2Uploader(dbxRawClientV2.uploadStyle(dbxRawClientV2.getHost().getContent(), "2/files/upload_session/append_v2", uploadSessionAppendArg, false, UploadSessionAppendArg.Serializer.INSTANCE), this.client.getUserId());
    }

    public UploadSessionAppendV2Uploader uploadSessionAppendV2(UploadSessionCursor uploadSessionCursor) {
        return uploadSessionAppendV2(new UploadSessionAppendArg(uploadSessionCursor));
    }

    public UploadSessionAppendV2Builder uploadSessionAppendV2Builder(UploadSessionCursor uploadSessionCursor) {
        return new UploadSessionAppendV2Builder(this, UploadSessionAppendArg.newBuilder(uploadSessionCursor));
    }

    public UploadSessionFinishUploader uploadSessionFinish(UploadSessionCursor uploadSessionCursor, CommitInfo commitInfo) {
        return uploadSessionFinish(new UploadSessionFinishArg(uploadSessionCursor, commitInfo));
    }

    public UploadSessionFinishUploader uploadSessionFinish(UploadSessionCursor uploadSessionCursor, CommitInfo commitInfo, String str) {
        String str2;
        if (str != null) {
            if (str.length() >= 64) {
                str2 = str.length() > 64 ? "String 'contentHash' is longer than 64" : "String 'contentHash' is shorter than 64";
            }
            jk.m6316(str2);
            return null;
        }
        return uploadSessionFinish(new UploadSessionFinishArg(uploadSessionCursor, commitInfo, str));
    }

    public UploadSessionFinishUploader uploadSessionFinish(UploadSessionFinishArg uploadSessionFinishArg) {
        DbxRawClientV2 dbxRawClientV2 = this.client;
        return new UploadSessionFinishUploader(dbxRawClientV2.uploadStyle(dbxRawClientV2.getHost().getContent(), "2/files/upload_session/finish", uploadSessionFinishArg, false, UploadSessionFinishArg.Serializer.INSTANCE), this.client.getUserId());
    }

    public UploadSessionFinishBatchLaunch uploadSessionFinishBatch(UploadSessionFinishBatchArg uploadSessionFinishBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (UploadSessionFinishBatchLaunch) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/upload_session/finish_batch", uploadSessionFinishBatchArg, false, UploadSessionFinishBatchArg.Serializer.INSTANCE, UploadSessionFinishBatchLaunch.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"upload_session/finish_batch\":", e));
        }
    }

    public UploadSessionFinishBatchLaunch uploadSessionFinishBatch(List<UploadSessionFinishArg> list) {
        return uploadSessionFinishBatch(new UploadSessionFinishBatchArg(list));
    }

    public UploadSessionFinishBatchJobStatus uploadSessionFinishBatchCheck(PollArg pollArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (UploadSessionFinishBatchJobStatus) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/upload_session/finish_batch/check", pollArg, false, PollArg.Serializer.INSTANCE, UploadSessionFinishBatchJobStatus.Serializer.INSTANCE, PollError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new PollErrorException("2/files/upload_session/finish_batch/check", e.getRequestId(), e.getUserMessage(), (PollError) e.getErrorValue());
        }
    }

    public UploadSessionFinishBatchJobStatus uploadSessionFinishBatchCheck(String str) {
        return uploadSessionFinishBatchCheck(new PollArg(str));
    }

    public UploadSessionFinishBatchResult uploadSessionFinishBatchV2(UploadSessionFinishBatchArg uploadSessionFinishBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (UploadSessionFinishBatchResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/upload_session/finish_batch_v2", uploadSessionFinishBatchArg, false, UploadSessionFinishBatchArg.Serializer.INSTANCE, UploadSessionFinishBatchResult.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"upload_session/finish_batch_v2\":", e));
        }
    }

    public UploadSessionFinishBatchResult uploadSessionFinishBatchV2(List<UploadSessionFinishArg> list) {
        return uploadSessionFinishBatchV2(new UploadSessionFinishBatchArg(list));
    }

    public UploadSessionStartUploader uploadSessionStart() {
        return uploadSessionStart(new UploadSessionStartArg());
    }

    public UploadSessionStartUploader uploadSessionStart(UploadSessionStartArg uploadSessionStartArg) {
        DbxRawClientV2 dbxRawClientV2 = this.client;
        return new UploadSessionStartUploader(dbxRawClientV2.uploadStyle(dbxRawClientV2.getHost().getContent(), "2/files/upload_session/start", uploadSessionStartArg, false, UploadSessionStartArg.Serializer.INSTANCE), this.client.getUserId());
    }

    public UploadSessionStartBatchResult uploadSessionStartBatch(long j) {
        return uploadSessionStartBatch(new UploadSessionStartBatchArg(j));
    }

    public UploadSessionStartBatchResult uploadSessionStartBatch(long j, UploadSessionType uploadSessionType) {
        return uploadSessionStartBatch(new UploadSessionStartBatchArg(j, uploadSessionType));
    }

    public UploadSessionStartBatchResult uploadSessionStartBatch(UploadSessionStartBatchArg uploadSessionStartBatchArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (UploadSessionStartBatchResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/files/upload_session/start_batch", uploadSessionStartBatchArg, false, UploadSessionStartBatchArg.Serializer.INSTANCE, UploadSessionStartBatchResult.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"upload_session/start_batch\":", e));
        }
    }

    public UploadSessionStartBuilder uploadSessionStartBuilder() {
        return new UploadSessionStartBuilder(this, UploadSessionStartArg.newBuilder());
    }
}
