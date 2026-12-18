package i;

import acr.browser.lightning.activity.UISettings;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.constant.StartPageShortcutStore;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.database.HistoryRecord;
import acr.browser.lightning.database.passwords.PasswordJsonCodec;
import acr.browser.lightning.database.passwords.PasswordManagerAuth;
import acr.browser.lightning.database.passwords.PasswordTsvCodec;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64InputStream;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.TorrentFile;
import com.aspsine.multithreaddownload.Tracker;
import com.aspsine.multithreaddownload.WebArchive;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.frostwire.jlibtorrent.AnnounceEntry;
import com.frostwire.jlibtorrent.FileStorage;
import com.frostwire.jlibtorrent.Priority;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.string_vector;
import com.google.firebase.messaging.Constants;
import com.turbr00t.idm.R;
import idm.internet.download.manager.IDMTileServicePrimary;
import idm.internet.download.manager.IDMTileServiceQuaternary;
import idm.internet.download.manager.IDMTileServiceSecondary;
import idm.internet.download.manager.IDMTileServiceTertiary;
import idm.internet.download.manager.adblocker.BadFilterInfo;
import idm.internet.download.manager.adblocker.ManualFilterInfo;
import idm.internet.download.manager.backup.BackupImporter$ImportResult;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.UserScriptWebsiteSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.crypto.BadPaddingException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class sd {
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static String m9142(String str) {
        zf.m10352(str);
        if (str.startsWith("page_filename_")) {
            str = str.substring(14);
        }
        zf.m10352(str);
        return str;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static boolean m9143(Element element, String str, boolean z) {
        NodeList elementsByTagName = element.getElementsByTagName(str);
        if (elementsByTagName == null || elementsByTagName.getLength() <= 0) {
            return z;
        }
        String textContent = elementsByTagName.item(0).getTextContent();
        if (textContent.equalsIgnoreCase("true")) {
            return true;
        }
        if (textContent.equalsIgnoreCase("false")) {
            return false;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0390, code lost:
    
        if (r12.value() != 0) goto L30;
     */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s80 m9144(Context context, DocumentBuilder documentBuilder, String str) {
        String m9146;
        boolean z;
        boolean m7948;
        Integer valueOf;
        float f;
        add_torrent_params add_torrent_paramsVar;
        Tracker[] trackerArr;
        byte[] m7038;
        documentBuilder.reset();
        Document parse = documentBuilder.parse(new InputSource(new StringReader(str)));
        NodeList elementsByTagName = parse.getElementsByTagName("downloadInfo");
        NodeList elementsByTagName2 = parse.getElementsByTagName("threadInfo");
        if (elementsByTagName.getLength() == 0) {
            return null;
        }
        Element element = (Element) elementsByTagName.item(0);
        DownloadInfo downloadInfo = new DownloadInfo(true);
        int m9148 = m9148(element, "version", 0);
        boolean m9143 = m9143(element, "is_torrent", false);
        downloadInfo.setKey(m9146(element, "tag", downloadInfo.getUUID()));
        downloadInfo.setUserAgent(m9146(element, "userAgent", ""));
        downloadInfo.setDir(m9146(element, "dir", ""));
        downloadInfo.setDirIsFolder(m9143(element, "dirIsFolder", m9143 && d43.f4106.get()));
        downloadInfo.setName(m9146(element, "name", ""));
        downloadInfo.setNameOrig(m9146(element, "original_name", ""));
        downloadInfo.setUri(m9146(element, "uri", ""));
        downloadInfo.setAudioUri(m9146(element, "audio_uri", ""));
        downloadInfo.setReferer(m9146(element, "referer", ""));
        downloadInfo.setRefererOriginal(m9146(element, "refererOriginal", ""));
        downloadInfo.setContentType(m9146(element, "contentType", ""));
        downloadInfo.setLength(m9149(element, "length", 0L));
        downloadInfo.setAcceptRanges(m9143(element, "acceptRanges", false));
        downloadInfo.setThreadnum(m9148(element, "threadnum", 0), false);
        downloadInfo.setThreadCount(m9148(element, "threadCount", downloadInfo.getThreadnum()));
        String m91462 = m9146(element, "user", "");
        if (m9148 >= 133) {
            m91462 = d43.m4413(m91462);
            m9146 = d43.m4413(m9146(element, "pass", ""));
        } else {
            m9146 = m9146(element, "pass", "");
        }
        downloadInfo.setCredentials(m91462, m9146);
        downloadInfo.setState(m9148(element, "state", 0));
        downloadInfo.setError(m9148(element, Constants.IPC_BUNDLE_KEY_SEND_ERROR, 0));
        downloadInfo.setType(m9148(element, "type", 0));
        downloadInfo.setMaxRetries(m9148(element, "maxRetries", d43.m4561(context, false).f11026));
        downloadInfo.setResume(m9148(element, "resume", 0));
        downloadInfo.setAddedOn(m9146(element, "addedOn", ""));
        downloadInfo.setCompletedOn(m9146(element, "completedOn", ""));
        downloadInfo.setScheduled(m9143(element, "scheduled", false));
        downloadInfo.setDownLimit(m9148(element, "downLimit", 0));
        downloadInfo.setUpLimit(m9148(element, "upLimit", 0));
        downloadInfo.setWifiOnly(m9143(element, "wifiOnly", d43.m4561(context, false).f11001));
        downloadInfo.setProxy(m9143(element, "proxy", d43.m4561(context, false).m7973()));
        downloadInfo.setRetry(m9143(element, "retry", d43.m4561(context, false).f11024));
        downloadInfo.setAdvanceDownloadMethod(m9143(element, "advanceDownloadMethod", d43.m4561(context, false).m7932()));
        downloadInfo.setLinkType(m9148(element, "linkType", 0));
        downloadInfo.setSpecialType(m9148(element, "specialType", 0));
        downloadInfo.setM3u8Threadnum(m9148(element, "m3u8Threadnum", downloadInfo.getThreadnum()));
        downloadInfo.setUseReferer(m9148(element, "useReferer", 1));
        downloadInfo.setUseDBResume(m9143(element, "useDBResume", false));
        downloadInfo.setCookies(m9146(element, "cookies", ""));
        downloadInfo.setOldM3u8Type(m9143(element, "old_m3u8_type", false));
        downloadInfo.setHasNoAudio(m9143(element, "has_no_audio", false));
        downloadInfo.setOldPartsType(m9143(element, "old_parts_type", false));
        downloadInfo.setConversionNeeded(m9143(element, "conversion_needed", false));
        NodeList elementsByTagName3 = element.getElementsByTagName("runtime");
        downloadInfo.setRuntime((elementsByTagName3 == null || elementsByTagName3.getLength() <= 0) ? 0.0d : d43.m4497(elementsByTagName3.item(0).getTextContent()));
        downloadInfo.setUseUuidForPartsName(m9143(element, "use_uuid4_parts", false));
        downloadInfo.setHidden(m9143(element, "hidden", false));
        downloadInfo.setOrderNum(m9148(element, "ordernum", 0));
        downloadInfo.setContentEncoding(m9146(element, "content_encoding", ""));
        downloadInfo.setActiveTime(m9149(element, "active_time", 0L));
        downloadInfo.setM3u8(m9143(element, "is_m3u8", false));
        downloadInfo.setM3u8EncryptedStream(m9143(element, "is_m3u8_encrypted", false));
        downloadInfo.setSplitFileType(m9143(element, "is_split_type", false));
        downloadInfo.setTotalPartsCount(m9148(element, "part_count", 0));
        downloadInfo.setTotalPartsFinished(m9148(element, "m3u8_percent_completeion", 0));
        downloadInfo.setVersion(m9148(element, "download_info_version", 0));
        downloadInfo.setFinished(m9149(element, "torrent_finished", 0L));
        downloadInfo.setfFmpegConcatRequired(m9143(element, "ffmpeg_concat_required", false));
        downloadInfo.setfFmpegConcatRequiredForAudio(m9143(element, "ffmpeg_concat_required_audio", false));
        downloadInfo.setfFmpegConcatRequiredForVideo(m9143(element, "ffmpeg_concat_required_video", false));
        downloadInfo.setIdentifier(m9146(element, "identifier", null));
        downloadInfo.setAdditionalHeaders(m9146(element, "additional_headers", null));
        downloadInfo.setM3u8DecryptionKeyRequired(m9143(element, "m3u8_key_req", false));
        downloadInfo.setInitialUrl(m9146(element, "initial_url", ""));
        downloadInfo.setSecureUri(m9143(element, "secure_uri", false));
        downloadInfo.setAdditionalFields(m9146(element, "additional_fields", ""));
        downloadInfo.setFlags(m9148(element, "flags", 0));
        downloadInfo.setScriptId(m9146(element, "script_id", null));
        downloadInfo.setScriptDownloadId(m9146(element, "script_download_id", null));
        downloadInfo.setSystemDownload(m9143(element, "system_download", false));
        downloadInfo.setSystemDownloadId(m9149(element, "system_download_id", -1L));
        if (m9143 && d43.f4106.get()) {
            try {
                Torrent torrent = new Torrent();
                torrent.setHash(m9146(element, "info_hash", ""));
                downloadInfo.setThreadnum(1, true);
                downloadInfo.setResume(true);
                downloadInfo.setAcceptRanges(true);
                downloadInfo.setMaxRetries(0);
                downloadInfo.setRetry(true);
                downloadInfo.setType(8);
                torrent.setSequential(m9143(element, "is_sequential", false));
                torrent.setDownSpeed(0L);
                torrent.setUpSpeed(0L);
                torrent.setAvailability(0.0d);
                torrent.setDownloadingMetadata(false);
                torrent.setSeeders(m9149(element, "torrent_seeders", 0L));
                torrent.setLeechers(m9149(element, "torrent_leechers", 0L));
                if (!d43.m4749(torrent.getResumeFile()) && (m7038 = new lx0(torrent.getResumeFile()).m7038()) != null) {
                    error_code error_codeVar = new error_code();
                    add_torrent_paramsVar = add_torrent_params.read_resume_data(Vectors.bytes2byte_vector(m7038), error_codeVar);
                }
                add_torrent_paramsVar = null;
                Priority[] m4594 = d43.m4594(m9146(element, "file_priorities", null));
                long[] m4592 = d43.m4592(m9146(element, "file_progress", null));
                if (!d43.m4749(torrent.getTorrentFile()) && new File(torrent.getTorrentFile()).exists()) {
                    TorrentInfo torrentInfo = new TorrentInfo(new File(torrent.getTorrentFile()));
                    torrent.setComment(torrentInfo.comment());
                    torrent.setTorrentCreationDate(torrentInfo.creationDate() * 1000);
                    torrent.setTotalPieces(torrentInfo.numPieces());
                    torrent.setPieceSize(torrentInfo.pieceLength());
                    TorrentFile[] torrentFileArr = new TorrentFile[torrentInfo.numFiles()];
                    FileStorage files = torrentInfo.files();
                    int i2 = 0;
                    while (i2 < torrentInfo.numFiles()) {
                        int i3 = i2;
                        torrentFileArr[i3] = new TorrentFile(i3, files.fileName(i2), files.filePath(i2), (m4592 == null || i2 >= m4592.length) ? 0L : m4592[i2], files.fileSize(i2), (m4594 == null || i2 >= m4594.length) ? Priority.NORMAL : m4594[i2]);
                        i2 = i3 + 1;
                    }
                    if (add_torrent_paramsVar != null) {
                        string_vector string_vectorVar = add_torrent_paramsVar.get_trackers();
                        int size = string_vectorVar.size();
                        trackerArr = new Tracker[size];
                        int i4 = 0;
                        while (i4 < size) {
                            trackerArr[i4] = new Tracker(string_vectorVar.get(i4), 3, "");
                            i4++;
                            size = size;
                        }
                    } else {
                        ArrayList<AnnounceEntry> trackers = torrentInfo.trackers();
                        int size2 = trackers.size();
                        trackerArr = new Tracker[size2];
                        int i5 = 0;
                        while (i5 < size2) {
                            trackerArr[i5] = new Tracker(trackers.get(i5).url(), 3, "");
                            i5++;
                            trackers = trackers;
                        }
                    }
                    torrent.setFiles(torrentFileArr);
                    torrent.setTrackers(trackerArr);
                }
                if (add_torrent_paramsVar != null) {
                    torrent.setNewTorrent(m9143(element, "new_torrent", false));
                    torrent.setUploaded(add_torrent_paramsVar.getTotal_uploaded());
                    torrent.setActiveTime(add_torrent_paramsVar.getActive_time());
                    torrent.setSeedingTime(add_torrent_paramsVar.getSeeding_time());
                    torrent.setDownloadedPieces(z41.m10292(add_torrent_paramsVar));
                } else {
                    torrent.setNewTorrent(true);
                }
                if (downloadInfo.getFinished() > 0) {
                    torrent.setShareRatio(torrent.getUploaded() / downloadInfo.getFinished());
                }
                if (downloadInfo.getLength() > 0 && downloadInfo.getLength() <= downloadInfo.getFinished()) {
                    downloadInfo.setState(105);
                }
                torrent.setNewTrackers(d43.m4591(m9146(element, "new_trackers", null)));
                downloadInfo.setTorrent(torrent);
            } catch (Exception unused) {
            }
        }
        if (m9148 >= 133) {
            z = false;
            m7948 = m9143(element, "move_file", false);
        } else {
            z = false;
            m7948 = d43.m4567(context).m7948(downloadInfo.isTorrent());
        }
        downloadInfo.setMoveFile(m7948);
        downloadInfo.setMoved(m9143(element, "moved", z));
        ArrayList arrayList = new ArrayList();
        TreeMap<Integer, Float> treeMap = new TreeMap<>();
        for (int i6 = 0; i6 < elementsByTagName2.getLength(); i6++) {
            Element element2 = (Element) elementsByTagName2.item(i6);
            ThreadInfo threadInfo = new ThreadInfo();
            threadInfo.m2644(downloadInfo.getUUID());
            threadInfo.f1790 = m9148(element2, "id", -1);
            threadInfo.f1793 = m9149(element2, "start", 0L);
            threadInfo.f1792 = m9149(element2, "end", 0L);
            threadInfo.f1787 = m9149(element2, "finished", 0L);
            threadInfo.f1788 = m9149(element2, "length", 0L);
            threadInfo.f1789 = m9149(element2, "position", 0L);
            threadInfo.f1802 = m9146(element2, "threadUrl", "");
            threadInfo.f1803 = m9146(element2, "threadUrlResoluted", "");
            threadInfo.f1797 = m9146(element2, "m3u8key", "");
            threadInfo.f1795 = m9146(element2, "m3u8iv", "");
            threadInfo.f1796 = m9148(element2, "split_file_type", 0);
            threadInfo.f1798 = m9143(element2, "has_byte_range", false);
            threadInfo.O = m9146(element2, "content_encoding", "");
            threadInfo.f1799 = m9148(element2, "m3u8_thread_type", 0);
            threadInfo.f1794 = m9146(element2, "m3u8_raw_url", "");
            arrayList.add(threadInfo);
            long j = threadInfo.f1788;
            if (j > 0) {
                long j2 = threadInfo.f1787;
                int i7 = threadInfo.f1790;
                if (j2 >= j) {
                    valueOf = Integer.valueOf(i7);
                    f = 1.0f;
                } else {
                    treeMap.put(Integer.valueOf(i7), Float.valueOf(((float) j2) / ((float) j)));
                }
            } else {
                valueOf = Integer.valueOf(threadInfo.f1790);
                f = 0.0f;
            }
            treeMap.put(valueOf, Float.valueOf(f));
        }
        downloadInfo.setPercents(treeMap);
        return new s80(downloadInfo, arrayList);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static String m9145(String str, TreeSet treeSet) {
        int i2 = 1;
        String trim = d43.m4429(str).trim();
        if (!(TextUtils.isEmpty(trim) ? false : treeSet.contains(trim.trim()))) {
            return trim;
        }
        String replaceFirst = trim.replaceFirst("_\\d+$", "");
        while (true) {
            StringBuilder m5294 = f30.m5294(replaceFirst, "_");
            int i3 = i2 + 1;
            m5294.append(i2);
            String sb = m5294.toString();
            if (!(TextUtils.isEmpty(sb) ? false : treeSet.contains(sb.trim()))) {
                return sb;
            }
            i2 = i3;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static String m9146(Element element, String str, String str2) {
        NodeList elementsByTagName = element.getElementsByTagName(str);
        return (elementsByTagName == null || elementsByTagName.getLength() <= 0) ? str2 : elementsByTagName.item(0).getTextContent();
    }

    /* JADX WARN: Code restructure failed: missing block: B:201:0x042e, code lost:
    
        throw new i.e2();
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0696, code lost:
    
        if (r0 != null) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x07ca, code lost:
    
        if (r0 != null) goto L352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:629:0x04cc, code lost:
    
        throw new i.e2();
     */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x0516, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:639:0x0517, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:640:0x0d48, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:641:0x0d49, code lost:
    
        r32 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:642:0x0518, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:643:0x0519, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x04cd, code lost:
    
        r3.flush();
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:649:0x04d3, code lost:
    
        r3 = i.d43.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:650:0x04d9, code lost:
    
        if (r0.m7014() != false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:651:0x04db, code lost:
    
        r3 = new java.io.File(r0.m7016() + ".bin");
     */
    /* JADX WARN: Code restructure failed: missing block: B:652:0x04f7, code lost:
    
        if (r3.exists() == false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:0x04f9, code lost:
    
        i.d43.m4375(r3, r0.m7011());
        i.d43.m4409(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:0x0503, code lost:
    
        r8.f18091 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0da4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0da9 A[Catch: all -> 0x0dde, TryCatch #24 {all -> 0x0dde, blocks: (B:129:0x0d9e, B:134:0x0da9, B:138:0x0dad, B:136:0x0dd8, B:153:0x0ddd), top: B:128:0x0d9e, outer: #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0630 A[Catch: all -> 0x0d42, TryCatch #8 {all -> 0x0d42, blocks: (B:272:0x0630, B:273:0x0633, B:286:0x0620, B:287:0x0698, B:291:0x0639, B:293:0x064a, B:295:0x0655, B:297:0x066a, B:298:0x066e, B:300:0x067a, B:302:0x0680, B:304:0x06ab, B:306:0x06b7, B:308:0x06bf, B:310:0x06c5, B:312:0x06da, B:314:0x06e0, B:315:0x06e8, B:317:0x06ee, B:319:0x0751, B:322:0x0765, B:324:0x0779, B:326:0x0783, B:329:0x07cc, B:330:0x079c, B:332:0x07a8, B:334:0x07b4, B:336:0x07d9, B:338:0x07e7, B:340:0x07ed, B:342:0x0802, B:344:0x0808, B:345:0x083f, B:351:0x080f, B:353:0x081b, B:355:0x0821, B:357:0x0836, B:359:0x083c, B:360:0x0848, B:362:0x0854, B:364:0x085a, B:366:0x086f, B:368:0x0875, B:370:0x088c, B:371:0x0890, B:373:0x0896, B:375:0x08a6, B:377:0x08c0, B:384:0x08cd, B:385:0x08ed, B:387:0x08f3, B:388:0x08fd, B:390:0x08d3, B:391:0x08d9, B:393:0x08df, B:396:0x0906, B:398:0x0914, B:400:0x091a, B:402:0x092f, B:404:0x0935, B:406:0x0943, B:407:0x0950, B:409:0x0956, B:411:0x096c, B:416:0x0972, B:417:0x097b, B:419:0x0981, B:420:0x0adf, B:422:0x0990, B:424:0x099e, B:426:0x09aa, B:428:0x09bf, B:430:0x09c5, B:431:0x0a9c, B:432:0x09cd, B:434:0x09d9, B:436:0x09e5, B:438:0x09fa, B:440:0x0a00, B:441:0x0a04, B:443:0x0a0a, B:445:0x0a1f, B:446:0x0a27, B:448:0x0a33, B:450:0x0a3f, B:452:0x0a54, B:454:0x0a5a, B:455:0x0adc, B:456:0x0a5f, B:458:0x0a6b, B:460:0x0a77, B:462:0x0a8c, B:464:0x0a92, B:465:0x0aa0, B:467:0x0aac, B:469:0x0ab6, B:471:0x0acb, B:473:0x0ad1, B:474:0x0ae5, B:476:0x0af3, B:478:0x0af9, B:480:0x0b03, B:481:0x0b14, B:483:0x0b22, B:485:0x0b28, B:487:0x0b3d, B:489:0x0b43, B:490:0x0b50, B:492:0x0b59, B:494:0x0b5f, B:496:0x0b69, B:502:0x0b76, B:507:0x0b82, B:512:0x0b8b, B:514:0x0b91, B:516:0x0b9b, B:517:0x0ba4, B:520:0x0bb2, B:522:0x0bbe, B:524:0x0bc4, B:526:0x0bd9, B:528:0x0bdf, B:529:0x0c01, B:531:0x0c07, B:533:0x0c17, B:599:0x0cfc), top: B:285:0x0620 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e6e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0e7f A[Catch: all -> 0x0e87, TRY_LEAVE, TryCatch #37 {all -> 0x0e87, blocks: (B:86:0x0e71, B:88:0x0e7f), top: B:85:0x0e71 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0e69 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v70, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v71 */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v77, types: [acr.browser.lightning.database.HistoryDatabase] */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r5v79 */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [idm.internet.download.manager.backup.BackupImporter$ImportResult] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14, types: [idm.internet.download.manager.backup.BackupImporter$ImportResult] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [idm.internet.download.manager.backup.BackupImporter$ImportResult] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v4, types: [idm.internet.download.manager.backup.BackupImporter$ImportResult] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BackupImporter$ImportResult m9147(Context context, HistoryDatabase historyDatabase, lx0 lx0Var, List list, we weVar, String str) {
        lx0 lx0Var2;
        DocumentBuilder documentBuilder;
        DocumentBuilder documentBuilder2;
        vf vfVar;
        String m7897;
        DocumentBuilder newDocumentBuilder;
        Integer num;
        vf vfVar2;
        DocumentBuilder documentBuilder3;
        boolean z;
        DocumentBuilder documentBuilder4;
        ZipInputStream zipInputStream;
        Throwable th;
        lx0 lx0Var3;
        String str2;
        String str3;
        DocumentBuilder documentBuilder5;
        ZipInputStream zipInputStream2;
        Iterator it;
        byte[] bArr;
        wf wfVar;
        DocumentBuilder documentBuilder6;
        Integer num2;
        Integer num3;
        String str4;
        zf zfVar;
        String str5;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        vf vfVar3;
        List list2;
        Iterator it2;
        Integer num8;
        vf vfVar4;
        Iterator it3;
        List<BadFilterInfo> list3;
        Map map;
        Set<String> set;
        List list4;
        List<ManualFilterInfo> list5;
        String str6;
        List list6;
        List list7;
        List<WebArchive> list8;
        List list9;
        boolean z2;
        boolean z3;
        HistoryDatabase historyDatabase2;
        List<BookMarkItem> list10;
        wf wfVar2;
        List list11;
        boolean z4;
        boolean z5;
        Context context2 = context;
        we weVar2 = weVar;
        String str7 = "/";
        Integer num9 = 6;
        if (weVar2.isCancelled()) {
            throw new e2();
        }
        if (d43.m4746(list)) {
            throw new Exception(context2.getString(R.string.no_option_selected));
        }
        BackupImporter$ImportResult m6233 = jc.m6233(lx0Var);
        if (m6233 != 0 && TextUtils.isEmpty(str)) {
            BackupImporter$ImportResult backupImporter$ImportResult = new BackupImporter$ImportResult(context2.getString(R.string.password_required_for_backup));
            backupImporter$ImportResult.f18087 = true;
            return backupImporter$ImportResult;
        }
        BackupImporter$ImportResult backupImporter$ImportResult2 = new BackupImporter$ImportResult(IDMContextWrapper.wrapWithAppLanguage(context2).getString(R.string.backup_restore_unknown_error));
        if (rz0.m9021(lx0Var.m7008()) && list.contains(15) && !PasswordManagerAuth.isPinSetUp(context2)) {
            lx0Var2 = lx0Var;
            try {
            } catch (IOException e) {
                if (m6233 != 0) {
                    for (Throwable th2 = e; th2 != null; th2 = th2.getCause()) {
                        if (th2 instanceof BadPaddingException) {
                            backupImporter$ImportResult2.f18093 = true;
                            backupImporter$ImportResult2.f18089 = context2.getString(R.string.wrong_password);
                        }
                    }
                }
                throw e;
            }
            if (m9151(lx0Var2, m6233, str, weVar2)) {
                backupImporter$ImportResult2.f18094 = true;
                backupImporter$ImportResult2.f18089 = context2.getString(R.string.backup_password_manager_setup_required);
                return backupImporter$ImportResult2;
            }
        } else {
            lx0Var2 = lx0Var;
        }
        zf zfVar2 = new zf(0);
        try {
            newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            num = 16;
            try {
                vfVar2 = new vf(context2, zfVar2, weVar2);
                try {
                } catch (Throwable th3) {
                    th = th3;
                    documentBuilder3 = newDocumentBuilder;
                }
            } catch (Throwable th4) {
                th = th4;
                documentBuilder = newDocumentBuilder;
                documentBuilder2 = documentBuilder;
                vfVar = null;
                if (documentBuilder2 != null) {
                }
                if (vfVar != null) {
                }
                try {
                    m7897 = d43.m4567(context2).m7897();
                    if (!d43.m4749(m7897)) {
                    }
                } catch (Throwable unused) {
                }
                rz0.m9049();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            documentBuilder = null;
        }
        try {
            try {
                if (rz0.m9021(lx0Var2.m7008())) {
                    try {
                        ArrayList m8992 = rz0.m8992(context2);
                        if (m8992.isEmpty()) {
                            str2 = null;
                        } else {
                            try {
                                str2 = (String) m8992.get(0);
                            } catch (Throwable th6) {
                                th = th6;
                                context2 = context;
                                z = m6233 == true ? 1 : 0;
                                documentBuilder4 = newDocumentBuilder;
                                zipInputStream = null;
                                m6233 = backupImporter$ImportResult2;
                                try {
                                    if (!TextUtils.isEmpty(str)) {
                                    }
                                    throw th;
                                } finally {
                                    d43.m4387(zipInputStream);
                                }
                            }
                        }
                        Integer num10 = 15;
                        try {
                            Integer num11 = 9;
                            File file = new File(context.getFilesDir(), "icons");
                            Integer num12 = 0;
                            String str8 = str2;
                            zipInputStream = new ZipInputStream(m6233 != 0 ? jc.m6236(lx0Var2.m7012(), str) : lx0Var2.m7012());
                            try {
                                InputStreamReader inputStreamReader = new InputStreamReader(zipInputStream);
                                byte[] bArr2 = new byte[8192];
                                String str9 = "";
                                boolean z6 = true;
                                m6233 = m6233;
                                loop0: while (true) {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    if (nextEntry == null) {
                                        context2 = context;
                                        boolean z7 = m6233 == true ? 1 : 0;
                                        DocumentBuilder documentBuilder7 = newDocumentBuilder;
                                        m6233 = backupImporter$ImportResult2;
                                        try {
                                            zipInputStream.closeEntry();
                                        } catch (Throwable unused2) {
                                        }
                                        zipInputStream.close();
                                        if (z6) {
                                            throw new Exception(context2.getString(R.string.invalid_file));
                                        }
                                        str3 = str9;
                                        documentBuilder3 = documentBuilder7;
                                    } else {
                                        if (weVar2.isCancelled()) {
                                            boolean z8 = m6233 == true ? 1 : 0;
                                            throw new e2();
                                        }
                                        zf.m10352(nextEntry.getName());
                                        Integer num13 = num12;
                                        boolean equals = nextEntry.getName().equals("settings.txt");
                                        context2 = context;
                                        String str10 = str7;
                                        Integer num14 = num9;
                                        Integer num15 = num;
                                        Integer num16 = num11;
                                        Integer num17 = num13;
                                        InputStreamReader inputStreamReader2 = inputStreamReader;
                                        z = m6233 == true ? 1 : 0;
                                        byte[] bArr3 = bArr2;
                                        try {
                                            if (equals) {
                                                m6233 = backupImporter$ImportResult2;
                                                DocumentBuilder documentBuilder8 = newDocumentBuilder;
                                                try {
                                                    m9152(context2, historyDatabase, documentBuilder8, vfVar2, zipInputStream, str8, list, m6233, weVar2);
                                                    documentBuilder4 = documentBuilder8;
                                                    zipInputStream2 = zipInputStream;
                                                    z4 = m6233;
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    documentBuilder4 = documentBuilder8;
                                                    if (!TextUtils.isEmpty(str)) {
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                m6233 = backupImporter$ImportResult2;
                                                DocumentBuilder documentBuilder9 = newDocumentBuilder;
                                                if (nextEntry.getName().equals("idm_settings.json")) {
                                                    try {
                                                        if (list.contains(num17)) {
                                                            Map map2 = (Map) d43.m4565().m10089(inputStreamReader2, new xc().getType());
                                                            if (!list.contains(5)) {
                                                                try {
                                                                    map2.remove("custom_rest_server_config");
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    documentBuilder4 = documentBuilder9;
                                                                    if (!TextUtils.isEmpty(str)) {
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                            String str11 = (String) map2.remove("abmfe");
                                                            String str12 = (String) map2.remove("abmflut");
                                                            String str13 = (String) map2.remove("dbfrl");
                                                            String str14 = (String) map2.remove("belpo");
                                                            documentBuilder5 = documentBuilder9;
                                                            try {
                                                                d43.m4465("true".equalsIgnoreCase(str11));
                                                                if (!TextUtils.isEmpty(str12)) {
                                                                    d43.m4222(d43.m4247(str12, 0L));
                                                                }
                                                                if (!TextUtils.isEmpty(str13)) {
                                                                    d43.m4477(str13);
                                                                }
                                                                if (!TextUtils.isEmpty(str14)) {
                                                                    rz0.m9052(context2, str14);
                                                                }
                                                                nx0 m4566 = d43.m4566(context2);
                                                                ((p7) m4566.f10423).getClass();
                                                                try {
                                                                    Iterator it4 = map2.entrySet().iterator();
                                                                    while (it4.hasNext()) {
                                                                        Map.Entry entry = (Map.Entry) it4.next();
                                                                        if (weVar.isCancelled()) {
                                                                            throw new e2();
                                                                        }
                                                                        if (entry.getValue() != null) {
                                                                            it = it4;
                                                                            if (!m4566.m7590((String) entry.getKey(), (String) entry.getValue())) {
                                                                                throw new IOException(context2.getString(R.string.backup_settings_save_failed));
                                                                            }
                                                                            if ("tile_action_p".equals(entry.getKey())) {
                                                                                try {
                                                                                    if (!rz0.m9083(context2, IDMTileServicePrimary.class, d43.m4248((String) entry.getValue()) != 16)) {
                                                                                    }
                                                                                } catch (Throwable unused3) {
                                                                                }
                                                                            } else if ("tile_action_s".equals(entry.getKey())) {
                                                                                if (!rz0.m9083(context2, IDMTileServiceSecondary.class, d43.m4248((String) entry.getValue()) != 16)) {
                                                                                }
                                                                            } else if ("tile_action_t".equals(entry.getKey())) {
                                                                                if (!rz0.m9083(context2, IDMTileServiceTertiary.class, d43.m4248((String) entry.getValue()) != 16)) {
                                                                                }
                                                                            } else if ("tile_action_q".equals(entry.getKey())) {
                                                                                if (!rz0.m9083(context2, IDMTileServiceQuaternary.class, d43.m4248((String) entry.getValue()) != 16)) {
                                                                                }
                                                                            }
                                                                            m6233.f18092 = true;
                                                                        } else {
                                                                            it = it4;
                                                                        }
                                                                        it4 = it;
                                                                    }
                                                                    map2.clear();
                                                                    m4566.m7609("server_check_day");
                                                                    m4566.m7609("idmp_show_icon_diag");
                                                                    ((p7) m4566.f10423).getClass();
                                                                    d43.m4561(context2, true);
                                                                    m6233.f18091 = true;
                                                                    if (!d43.m4717(context2)) {
                                                                        d43.m4567(context2).getClass();
                                                                        DataUsageInfo m7826 = ox0.m7826();
                                                                        d43.m4567(context2).getClass();
                                                                        DataUsageInfo m7829 = ox0.m7829();
                                                                        d43.m4567(context2).getClass();
                                                                        DataUsageInfo m7830 = ox0.m7830();
                                                                        v00 v00Var = v00.f14937;
                                                                        if (m7826 != null && m7826.isEnabled()) {
                                                                            m7826.setEnabled(false);
                                                                            d43.m4567(context2).getClass();
                                                                            ox0.m7832(m7826, v00Var);
                                                                        }
                                                                        if (m7829 != null && m7829.isEnabled()) {
                                                                            m7829.setEnabled(false);
                                                                            d43.m4567(context2).getClass();
                                                                            ox0.m7833(m7829, v00Var);
                                                                        }
                                                                        if (m7830 != null && m7830.isEnabled()) {
                                                                            m7830.setEnabled(false);
                                                                            d43.m4567(context2).getClass();
                                                                            ox0.m7834(m7830, v00Var);
                                                                        }
                                                                    }
                                                                    rz0.m9059(context2, null);
                                                                    zipInputStream2 = zipInputStream;
                                                                    documentBuilder4 = documentBuilder5;
                                                                    z4 = m6233;
                                                                } catch (Throwable th9) {
                                                                    ((p7) m4566.f10423).getClass();
                                                                    d43.m4561(context2, true);
                                                                    throw th9;
                                                                }
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                documentBuilder4 = documentBuilder5;
                                                                if (!TextUtils.isEmpty(str)) {
                                                                }
                                                                throw th;
                                                            }
                                                        } else {
                                                            zipInputStream2 = zipInputStream;
                                                            documentBuilder4 = documentBuilder9;
                                                            z4 = m6233;
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        documentBuilder5 = documentBuilder9;
                                                    }
                                                } else {
                                                    documentBuilder5 = documentBuilder9;
                                                    if (nextEntry.getName().equals("ui_settings.json")) {
                                                        if (list.contains(num17)) {
                                                            String str15 = (String) d43.m4565().m10085(inputStreamReader2, String.class);
                                                            if (!TextUtils.isEmpty(str15)) {
                                                                UISettings.getInstance(context2).importFromJson(str15);
                                                                m6233.f18091 = true;
                                                            }
                                                        }
                                                    } else if (!nextEntry.getName().equals("key_browser_menu_strip.json")) {
                                                        if (!nextEntry.getName().startsWith("shortcut_icon_")) {
                                                            bArr = bArr3;
                                                            if (nextEntry.getName().startsWith("tile_")) {
                                                                try {
                                                                    if (list.contains(num17)) {
                                                                        String name = nextEntry.getName();
                                                                        File publishedTileIconDirectory = StartPageShortcutStore.getPublishedTileIconDirectory(context2);
                                                                        if (publishedTileIconDirectory.isDirectory() || publishedTileIconDirectory.mkdirs() || publishedTileIconDirectory.isDirectory()) {
                                                                            xf m10360 = zfVar2.m10360(publishedTileIconDirectory);
                                                                            lx0 m9917 = m10360.m9917(name);
                                                                            try {
                                                                                wf m9916 = m10360.m9916(m9917);
                                                                                while (true) {
                                                                                    try {
                                                                                        int read = zipInputStream.read(bArr);
                                                                                        zipInputStream2 = zipInputStream;
                                                                                        if (read == -1) {
                                                                                            break;
                                                                                        }
                                                                                        try {
                                                                                            if (weVar.isCancelled()) {
                                                                                                break;
                                                                                            }
                                                                                            m9916.write(bArr, 0, read);
                                                                                            zipInputStream = zipInputStream2;
                                                                                        } catch (Throwable th12) {
                                                                                            th = th12;
                                                                                            wfVar = m9916;
                                                                                            d43.m4387(wfVar);
                                                                                            throw th;
                                                                                            break;
                                                                                        }
                                                                                    } catch (Throwable th13) {
                                                                                        th = th13;
                                                                                        zipInputStream2 = zipInputStream;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th14) {
                                                                                th = th14;
                                                                                zipInputStream2 = zipInputStream;
                                                                                wfVar = null;
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (Throwable th15) {
                                                                    th = th15;
                                                                    zipInputStream2 = zipInputStream;
                                                                }
                                                            } else {
                                                                zipInputStream2 = zipInputStream;
                                                                int i2 = 7;
                                                                if (nextEntry.getName().startsWith("download_info_")) {
                                                                    try {
                                                                        if (list.contains(1)) {
                                                                            String str16 = (String) d43.m4565().m10085(inputStreamReader2, String.class);
                                                                            if (!TextUtils.isEmpty(str16)) {
                                                                                documentBuilder6 = documentBuilder5;
                                                                                try {
                                                                                    s80 m9144 = m9144(context2, documentBuilder6, str16);
                                                                                    if (m9144 != null) {
                                                                                        vfVar2.m9689(1, new bi1(m9144, i2));
                                                                                        m9144.m9109();
                                                                                    }
                                                                                    m6233.f18090 = true;
                                                                                } catch (Throwable th16) {
                                                                                    th = th16;
                                                                                    documentBuilder4 = documentBuilder6;
                                                                                    zipInputStream = zipInputStream2;
                                                                                    if (!TextUtils.isEmpty(str)) {
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        }
                                                                        documentBuilder6 = documentBuilder5;
                                                                    } catch (Throwable th17) {
                                                                        th = th17;
                                                                        documentBuilder6 = documentBuilder5;
                                                                    }
                                                                } else {
                                                                    documentBuilder6 = documentBuilder5;
                                                                    if (!nextEntry.getName().equals("key_bookmarks.json")) {
                                                                        if (!nextEntry.getName().equals("key_history.json")) {
                                                                            bArr3 = bArr;
                                                                            documentBuilder4 = documentBuilder6;
                                                                            if (nextEntry.getName().equals("key_last_saved_tabs_2.json")) {
                                                                                z4 = m6233;
                                                                                if (list.contains(4)) {
                                                                                    list9 = (List) p7.m8078().m8079(inputStreamReader2, new nd().getType());
                                                                                    z4 = m6233;
                                                                                    if (list9 != null) {
                                                                                        vfVar2.m9690(list9);
                                                                                    }
                                                                                }
                                                                            } else if (nextEntry.getName().equals("key_passwords.json")) {
                                                                                z4 = m6233;
                                                                                if (list.contains(5)) {
                                                                                    list9 = (List) p7.m8078().m8079(inputStreamReader2, new od().getType());
                                                                                    vfVar2.m9678(list9);
                                                                                    z4 = m6233;
                                                                                }
                                                                            } else {
                                                                                if (nextEntry.getName().equals("key_saved_pages.json")) {
                                                                                    num2 = num14;
                                                                                    if (!list.contains(num2) || TextUtils.isEmpty(str8) || (list8 = (List) p7.m8078().m8079(inputStreamReader2, new pd().getType())) == null || list8.isEmpty()) {
                                                                                        num3 = num17;
                                                                                        str4 = str10;
                                                                                        zfVar = zfVar2;
                                                                                    } else {
                                                                                        vfVar2.m9689(7, null);
                                                                                        for (WebArchive webArchive : list8) {
                                                                                            String path = webArchive.getPath();
                                                                                            zf.m10352(path);
                                                                                            String icon_path = webArchive.getIcon_path();
                                                                                            zf.m10352(icon_path);
                                                                                            List list12 = list8;
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            sb.append(str8);
                                                                                            Integer num18 = num17;
                                                                                            String str17 = str10;
                                                                                            sb.append(str17);
                                                                                            sb.append(m9142(path));
                                                                                            webArchive.setPath(sb.toString());
                                                                                            webArchive.setIcon_path(str8 + str17 + icon_path);
                                                                                            vfVar2.m9686();
                                                                                            vfVar2.m9689(8, new m1(webArchive, path, icon_path, 6));
                                                                                            list8 = list12;
                                                                                            zfVar2 = zfVar2;
                                                                                            str10 = str17;
                                                                                            num17 = num18;
                                                                                        }
                                                                                        num3 = num17;
                                                                                        str4 = str10;
                                                                                        zfVar = zfVar2;
                                                                                        list8.clear();
                                                                                    }
                                                                                } else {
                                                                                    num2 = num14;
                                                                                    num3 = num17;
                                                                                    str4 = str10;
                                                                                    zfVar = zfVar2;
                                                                                    if (nextEntry.getName().equals("key_domain_part_limit.json")) {
                                                                                        if (list.contains(7)) {
                                                                                            list7 = (List) p7.m8078().m8079(inputStreamReader2, new qd().getType());
                                                                                            vfVar2.m9679(list7);
                                                                                            if (list7 != null) {
                                                                                                list7.clear();
                                                                                            }
                                                                                        }
                                                                                    } else if (!nextEntry.getName().equals("key_website_limit.json")) {
                                                                                        Integer num19 = num16;
                                                                                        if (nextEntry.getName().equals("key_adblock_whitelist2.json")) {
                                                                                            if (list.contains(num19) && (list6 = (List) p7.m8078().m8079(inputStreamReader2, new nc().getType())) != null && list6.size() > 0) {
                                                                                                vfVar2.m9683(list6);
                                                                                                m6233.f18085 = true;
                                                                                                list6.clear();
                                                                                            }
                                                                                            num4 = num19;
                                                                                            str5 = str4;
                                                                                        } else if (nextEntry.getName().equals("key_adblock_filter_sources.json")) {
                                                                                            if (list.contains(num19) && (list6 = (List) p7.m8078().m8079(inputStreamReader2, new oc().getType())) != null && !list6.isEmpty()) {
                                                                                                vfVar2.m9681(list6);
                                                                                                list6.clear();
                                                                                            }
                                                                                            num4 = num19;
                                                                                            str5 = str4;
                                                                                        } else {
                                                                                            if (!nextEntry.getName().equals("key_adblock_manual_filters.json")) {
                                                                                                str5 = str4;
                                                                                                if (!nextEntry.getName().equals("key_adblock_bad_filters.json")) {
                                                                                                    num4 = num19;
                                                                                                    if (nextEntry.getName().equals("key_drm_video_play_response.json")) {
                                                                                                        if (list.contains(10) && (map = (Map) d43.m4565().m10089(inputStreamReader2, new rc().getType())) != null && !map.isEmpty()) {
                                                                                                            vfVar2.m9677(map);
                                                                                                            m6233.f18085 = true;
                                                                                                            map.clear();
                                                                                                        }
                                                                                                    } else if (!nextEntry.getName().equals("key_disable_context_menu_response.json")) {
                                                                                                        if (nextEntry.getName().equals("key_site_settings.json")) {
                                                                                                            if (list.contains(12) && (list3 = (List) p7.m8078().m8079(inputStreamReader2, new tc().getType())) != null && !list3.isEmpty()) {
                                                                                                                vfVar2.m9684(list3);
                                                                                                                m6233.f18085 = true;
                                                                                                            }
                                                                                                        } else if (nextEntry.getName().equals("key_domain_to_app_mapping.json")) {
                                                                                                            if (list.contains(13) && (map = (Map) d43.m4565().m10089(inputStreamReader2, new uc().getType())) != null && !map.isEmpty()) {
                                                                                                                vfVar2.m9680(context2.getString(R.string.record_already_exists), map);
                                                                                                                map.clear();
                                                                                                            }
                                                                                                        } else if (!nextEntry.getName().equals("hide_element_rules.json")) {
                                                                                                            num5 = num10;
                                                                                                            if (nextEntry.getName().equals("browser_passwords.json")) {
                                                                                                                if (list.contains(num5)) {
                                                                                                                    List<PasswordTsvCodec.Record> read2 = PasswordJsonCodec.read(zipInputStream2);
                                                                                                                    if (!read2.isEmpty()) {
                                                                                                                    }
                                                                                                                }
                                                                                                                num6 = num15;
                                                                                                            } else {
                                                                                                                num6 = num15;
                                                                                                                if (!nextEntry.getName().equals("userscripts.json")) {
                                                                                                                    if (!nextEntry.getName().equals("userscript_website_sources.json")) {
                                                                                                                        num7 = num5;
                                                                                                                        vfVar3 = vfVar2;
                                                                                                                        num15 = num6;
                                                                                                                        if (list.contains(num2) && !TextUtils.isEmpty(str8) && (nextEntry.getName().startsWith("icon_") || nextEntry.getName().startsWith("page_"))) {
                                                                                                                            try {
                                                                                                                                vfVar3.m9691(zfVar, new File(str8), nextEntry.getName(), m9142(nextEntry.getName()), zipInputStream2, bArr3);
                                                                                                                                vfVar2 = vfVar3;
                                                                                                                                zfVar = zfVar;
                                                                                                                                zipInputStream = zipInputStream2;
                                                                                                                                m6233 = m6233;
                                                                                                                            } catch (Throwable th18) {
                                                                                                                                th = th18;
                                                                                                                                vfVar2 = vfVar3;
                                                                                                                                zipInputStream = zipInputStream2;
                                                                                                                                if (!TextUtils.isEmpty(str)) {
                                                                                                                                }
                                                                                                                                throw th;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else if (list.contains(num6) && (list2 = (List) d43.m4565().m10089(inputStreamReader2, new yc().getType())) != null && !list2.isEmpty()) {
                                                                                                                        k13 m6389 = k13.m6389(context2);
                                                                                                                        ArrayList m6421 = m6389.m6421();
                                                                                                                        List m7933 = d43.m4567(context2).m7933();
                                                                                                                        num7 = num5;
                                                                                                                        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                                                                                                                        ArrayList arrayList = new ArrayList();
                                                                                                                        Iterator it5 = m6421.iterator();
                                                                                                                        while (it5.hasNext()) {
                                                                                                                            UserScriptWebsiteSource userScriptWebsiteSource = (UserScriptWebsiteSource) it5.next();
                                                                                                                            if (TextUtils.isEmpty(userScriptWebsiteSource.getTitle())) {
                                                                                                                                vfVar4 = vfVar2;
                                                                                                                            } else {
                                                                                                                                vfVar4 = vfVar2;
                                                                                                                                try {
                                                                                                                                    treeSet.add(userScriptWebsiteSource.getTitle().trim());
                                                                                                                                } catch (Throwable th19) {
                                                                                                                                    th = th19;
                                                                                                                                    vfVar2 = vfVar4;
                                                                                                                                    zipInputStream = zipInputStream2;
                                                                                                                                    if (!TextUtils.isEmpty(str) && z) {
                                                                                                                                        for (th = th; th != null; th = th.getCause()) {
                                                                                                                                            if (th instanceof BadPaddingException) {
                                                                                                                                                m6233.f18093 = true;
                                                                                                                                                m6233.f18089 = context2.getString(R.string.wrong_password);
                                                                                                                                                if (documentBuilder4 != null) {
                                                                                                                                                    try {
                                                                                                                                                        documentBuilder4.reset();
                                                                                                                                                    } catch (Throwable unused4) {
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    vfVar2.close();
                                                                                                                                                } catch (Throwable unused5) {
                                                                                                                                                }
                                                                                                                                                String m78972 = d43.m4567(context2).m7897();
                                                                                                                                                if (!d43.m4749(m78972)) {
                                                                                                                                                    lx0Var3 = new lx0(m78972);
                                                                                                                                                    m6233 = m6233;
                                                                                                                                                    lx0Var3.m7027();
                                                                                                                                                }
                                                                                                                                                rz0.m9049();
                                                                                                                                                return m6233;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    throw th;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            if (!TextUtils.isEmpty(userScriptWebsiteSource.getUrl())) {
                                                                                                                                arrayList.add(userScriptWebsiteSource.getUrl());
                                                                                                                            }
                                                                                                                            vfVar2 = vfVar4;
                                                                                                                        }
                                                                                                                        vfVar3 = vfVar2;
                                                                                                                        if (m7933 != null) {
                                                                                                                            Iterator it6 = ((ArrayList) m7933).iterator();
                                                                                                                            while (it6.hasNext()) {
                                                                                                                                yx2 yx2Var = (yx2) it6.next();
                                                                                                                                if (yx2Var != null) {
                                                                                                                                    if (!TextUtils.isEmpty(yx2Var.f17012)) {
                                                                                                                                        treeSet.add(yx2Var.f17012.trim());
                                                                                                                                    }
                                                                                                                                    if (!TextUtils.isEmpty(yx2Var.f17013)) {
                                                                                                                                        arrayList.add(yx2Var.f17013);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        Iterator it7 = list2.iterator();
                                                                                                                        while (it7.hasNext()) {
                                                                                                                            UserScriptWebsiteSource userScriptWebsiteSource2 = (UserScriptWebsiteSource) it7.next();
                                                                                                                            if (userScriptWebsiteSource2 != null && !m9150(arrayList, userScriptWebsiteSource2.getUrl())) {
                                                                                                                                try {
                                                                                                                                    userScriptWebsiteSource2.setTitle(m9145(userScriptWebsiteSource2.getTitle(), treeSet));
                                                                                                                                    it2 = it7;
                                                                                                                                    num8 = num6;
                                                                                                                                    try {
                                                                                                                                        userScriptWebsiteSource2.setId(0L);
                                                                                                                                        m6389.m6458(userScriptWebsiteSource2);
                                                                                                                                        treeSet.add(userScriptWebsiteSource2.getTitle().trim());
                                                                                                                                        arrayList.add(userScriptWebsiteSource2.getUrl());
                                                                                                                                    } catch (Exception unused6) {
                                                                                                                                    }
                                                                                                                                } catch (Exception unused7) {
                                                                                                                                }
                                                                                                                                it7 = it2;
                                                                                                                                num6 = num8;
                                                                                                                            }
                                                                                                                            it2 = it7;
                                                                                                                            num8 = num6;
                                                                                                                            it7 = it2;
                                                                                                                            num6 = num8;
                                                                                                                        }
                                                                                                                        num15 = num6;
                                                                                                                        list2.clear();
                                                                                                                    }
                                                                                                                    vfVar2 = vfVar3;
                                                                                                                } else if (list.contains(num6)) {
                                                                                                                    List list13 = (List) d43.m4565().m10089(inputStreamReader2, new wc().getType());
                                                                                                                    if (list13 != null && !list13.isEmpty()) {
                                                                                                                        ArrayList arrayList2 = new ArrayList(list13.size());
                                                                                                                        for (Iterator it8 = list13.iterator(); it8.hasNext(); it8 = it3) {
                                                                                                                            try {
                                                                                                                                UserScript from = UserScript.from((String) it8.next());
                                                                                                                                if (k13.m6397(from)) {
                                                                                                                                    it3 = it8;
                                                                                                                                    try {
                                                                                                                                        from.setId(0L);
                                                                                                                                        arrayList2.add(from);
                                                                                                                                    } catch (Exception unused8) {
                                                                                                                                        str9 = context2.getString(R.string.userscripts_restore_partial);
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    str9 = context2.getString(R.string.userscripts_restore_partial);
                                                                                                                                    it3 = it8;
                                                                                                                                }
                                                                                                                            } catch (Exception unused9) {
                                                                                                                                it3 = it8;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (!arrayList2.isEmpty() && !k13.m6389(context2).m6459(arrayList2)) {
                                                                                                                            str9 = context2.getString(R.string.userscripts_restore_partial);
                                                                                                                        }
                                                                                                                        arrayList2.clear();
                                                                                                                        list13.clear();
                                                                                                                    }
                                                                                                                }
                                                                                                                num7 = num5;
                                                                                                                vfVar3 = vfVar2;
                                                                                                                num15 = num6;
                                                                                                                vfVar2 = vfVar3;
                                                                                                            }
                                                                                                        } else if (list.contains(14) && (list3 = (List) p7.m8078().m8079(inputStreamReader2, new vc().getType())) != null && !list3.isEmpty()) {
                                                                                                            rz0.m8972(context2).m10385(list3, false);
                                                                                                            rz0.m9032(context2);
                                                                                                            m6233.f18085 = true;
                                                                                                        }
                                                                                                        zipInputStream = zipInputStream2;
                                                                                                        m6233 = m6233;
                                                                                                    } else if (list.contains(11) && (set = (Set) d43.m4565().m10089(inputStreamReader2, new sc().getType())) != null && !set.isEmpty()) {
                                                                                                        for (String str18 : set) {
                                                                                                            vfVar2.m9686();
                                                                                                            vfVar2.m9689(18, new mf(str18, 1));
                                                                                                        }
                                                                                                        m6233.f18085 = true;
                                                                                                        set.clear();
                                                                                                    }
                                                                                                    num7 = num5;
                                                                                                    num15 = num6;
                                                                                                    zipInputStream = zipInputStream2;
                                                                                                    m6233 = m6233;
                                                                                                } else if (list.contains(num19) && (list3 = (List) p7.m8078().m8079(inputStreamReader2, new qc().getType())) != null && !list3.isEmpty()) {
                                                                                                    zj0 m8972 = rz0.m8972(context2);
                                                                                                    HashSet m10379 = m8972.m10379();
                                                                                                    if (m10379.isEmpty()) {
                                                                                                        num4 = num19;
                                                                                                        list4 = list3;
                                                                                                    } else {
                                                                                                        ArrayList arrayList3 = new ArrayList(list3.size());
                                                                                                        for (BadFilterInfo badFilterInfo : list3) {
                                                                                                            Integer num20 = num19;
                                                                                                            if (!m10379.contains(Integer.valueOf(badFilterInfo.getId()))) {
                                                                                                                arrayList3.add(badFilterInfo);
                                                                                                            }
                                                                                                            num19 = num20;
                                                                                                        }
                                                                                                        num4 = num19;
                                                                                                        m10379.clear();
                                                                                                        list4 = arrayList3;
                                                                                                    }
                                                                                                    if (!list4.isEmpty()) {
                                                                                                        m8972.m10387(list4);
                                                                                                        m6233.f18085 = true;
                                                                                                        list4.clear();
                                                                                                    }
                                                                                                }
                                                                                                list3.clear();
                                                                                            } else if (!list.contains(num19) || (list5 = (List) p7.m8078().m8079(inputStreamReader2, new pc().getType())) == null || list5.size() <= 0) {
                                                                                                str5 = str4;
                                                                                            } else {
                                                                                                HashSet hashSet = new HashSet(list5.size());
                                                                                                zj0 m89722 = rz0.m8972(context2);
                                                                                                HashSet m10390 = m89722.m10390();
                                                                                                if (m10390.isEmpty()) {
                                                                                                    str5 = str4;
                                                                                                    Iterator it9 = list5.iterator();
                                                                                                    while (it9.hasNext()) {
                                                                                                        hashSet.add(((ManualFilterInfo) it9.next()).getFilter());
                                                                                                    }
                                                                                                } else {
                                                                                                    for (ManualFilterInfo manualFilterInfo : list5) {
                                                                                                        if (TextUtils.isEmpty(manualFilterInfo.getFilter())) {
                                                                                                            str6 = str4;
                                                                                                        } else {
                                                                                                            str6 = str4;
                                                                                                            if (!m10390.contains(Integer.valueOf(manualFilterInfo.getFilter().toUpperCase(Locale.ROOT).hashCode()))) {
                                                                                                                hashSet.add(manualFilterInfo.getFilter());
                                                                                                            }
                                                                                                        }
                                                                                                        str4 = str6;
                                                                                                    }
                                                                                                    str5 = str4;
                                                                                                    m10390.clear();
                                                                                                }
                                                                                                if (!hashSet.isEmpty()) {
                                                                                                    m89722.m10386(hashSet, false);
                                                                                                    m6233.f18085 = true;
                                                                                                    hashSet.clear();
                                                                                                }
                                                                                                list5.clear();
                                                                                            }
                                                                                            num4 = num19;
                                                                                        }
                                                                                        num5 = num10;
                                                                                        num6 = num15;
                                                                                        num7 = num5;
                                                                                        num15 = num6;
                                                                                        zipInputStream = zipInputStream2;
                                                                                        m6233 = m6233;
                                                                                    } else if (list.contains(8)) {
                                                                                        list7 = (List) p7.m8078().m8079(inputStreamReader2, new rd().getType());
                                                                                        vfVar2.m9685(list7);
                                                                                    }
                                                                                    zipInputStream.closeEntry();
                                                                                    num9 = num2;
                                                                                    inputStreamReader = inputStreamReader2;
                                                                                    weVar2 = weVar;
                                                                                    backupImporter$ImportResult2 = m6233;
                                                                                    num10 = num7;
                                                                                    bArr2 = bArr3;
                                                                                    m6233 = z;
                                                                                    zfVar2 = zfVar;
                                                                                    num = num15;
                                                                                    num12 = num3;
                                                                                    newDocumentBuilder = documentBuilder4;
                                                                                    str7 = str5;
                                                                                    num11 = num4;
                                                                                    z6 = false;
                                                                                }
                                                                                str5 = str4;
                                                                                num7 = num10;
                                                                                zipInputStream = zipInputStream2;
                                                                                num4 = num16;
                                                                                m6233 = m6233;
                                                                                zipInputStream.closeEntry();
                                                                                num9 = num2;
                                                                                inputStreamReader = inputStreamReader2;
                                                                                weVar2 = weVar;
                                                                                backupImporter$ImportResult2 = m6233;
                                                                                num10 = num7;
                                                                                bArr2 = bArr3;
                                                                                m6233 = z;
                                                                                zfVar2 = zfVar;
                                                                                num = num15;
                                                                                num12 = num3;
                                                                                newDocumentBuilder = documentBuilder4;
                                                                                str7 = str5;
                                                                                num11 = num4;
                                                                                z6 = false;
                                                                            }
                                                                        } else if (list.contains(3) && (list9 = (List) p7.m8078().m8079(inputStreamReader2, new md().getType())) != null) {
                                                                            ?? beginTransaction = historyDatabase.beginTransaction();
                                                                            try {
                                                                                Iterator it10 = list9.iterator();
                                                                                while (it10.hasNext()) {
                                                                                    HistoryRecord historyRecord = (HistoryRecord) it10.next();
                                                                                    byte[] bArr4 = bArr;
                                                                                    String url = historyRecord.getUrl();
                                                                                    documentBuilder4 = documentBuilder6;
                                                                                    try {
                                                                                        String title = historyRecord.getTitle();
                                                                                        Iterator it11 = it10;
                                                                                        long modifiedDate = historyRecord.getModifiedDate();
                                                                                        boolean z9 = beginTransaction == true ? 1 : 0;
                                                                                        beginTransaction = historyDatabase;
                                                                                        try {
                                                                                            beginTransaction.visitHistoryItem(url, title, modifiedDate);
                                                                                            it10 = it11;
                                                                                            beginTransaction = z9;
                                                                                            bArr = bArr4;
                                                                                            documentBuilder6 = documentBuilder4;
                                                                                        } catch (Throwable th20) {
                                                                                            th = th20;
                                                                                            historyDatabase2 = beginTransaction;
                                                                                            z3 = z9;
                                                                                            if (z3) {
                                                                                                historyDatabase2.endTransaction();
                                                                                            }
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (Throwable th21) {
                                                                                        th = th21;
                                                                                        z2 = beginTransaction;
                                                                                        z3 = z2;
                                                                                        historyDatabase2 = historyDatabase;
                                                                                        if (z3) {
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                bArr3 = bArr;
                                                                                documentBuilder4 = documentBuilder6;
                                                                                if (beginTransaction == true ? 1 : 0) {
                                                                                    historyDatabase.setTransactionSuccessful();
                                                                                    try {
                                                                                        historyDatabase.endTransaction();
                                                                                    } catch (Throwable th22) {
                                                                                        th = th22;
                                                                                        zipInputStream = zipInputStream2;
                                                                                        if (!TextUtils.isEmpty(str)) {
                                                                                            while (th != null) {
                                                                                            }
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th23) {
                                                                                th = th23;
                                                                                documentBuilder4 = documentBuilder6;
                                                                                z2 = beginTransaction;
                                                                            }
                                                                        }
                                                                        list9.clear();
                                                                        z4 = m6233;
                                                                    } else if (list.contains(2) && (list10 = (List) p7.m8078().m8079(inputStreamReader2, new ld().getType())) != null) {
                                                                        BrowserApp.getAppComponent().bookmarkManager().restoreBookmarks(context2, list10);
                                                                        list10.clear();
                                                                        m6233.f18091 = true;
                                                                    }
                                                                }
                                                                bArr3 = bArr;
                                                                documentBuilder4 = documentBuilder6;
                                                                z4 = m6233;
                                                            }
                                                        } else if (list.contains(num17)) {
                                                            try {
                                                                xf m103602 = zfVar2.m10360(file);
                                                                lx0 m99172 = m103602.m9917(nextEntry.getName().substring(14));
                                                                wfVar2 = m103602.m9916(m99172);
                                                                bArr = bArr3;
                                                                while (true) {
                                                                    try {
                                                                        int read3 = zipInputStream.read(bArr);
                                                                        if (read3 < 0) {
                                                                            lx0 lx0Var4 = m99172;
                                                                            wfVar2.flush();
                                                                            wfVar2.close();
                                                                            if (!lx0Var4.m7014()) {
                                                                                File file2 = new File(lx0Var4.m7016() + ".bin");
                                                                                if (file2.exists()) {
                                                                                    d43.m4375(file2, lx0Var4.m7011());
                                                                                    d43.m4409(file2);
                                                                                }
                                                                            }
                                                                            HashMap hashMap = d43.O;
                                                                        } else {
                                                                            if (weVar.isCancelled()) {
                                                                                break loop0;
                                                                            }
                                                                            wfVar2.write(bArr, 0, read3);
                                                                            m99172 = m99172;
                                                                        }
                                                                    } catch (Throwable th24) {
                                                                        th = th24;
                                                                        d43.m4387(wfVar2);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th25) {
                                                                th = th25;
                                                                wfVar2 = null;
                                                            }
                                                        } else {
                                                            bArr = bArr3;
                                                        }
                                                        zipInputStream2 = zipInputStream;
                                                        documentBuilder6 = documentBuilder5;
                                                        bArr3 = bArr;
                                                        documentBuilder4 = documentBuilder6;
                                                        z4 = m6233;
                                                    } else if (list.contains(num17) && (list11 = (List) p7.m8078().m8079(inputStreamReader2, new id().getType())) != null && !list11.isEmpty()) {
                                                        vfVar2.m9688(list11);
                                                        list11.clear();
                                                    }
                                                    zipInputStream2 = zipInputStream;
                                                    documentBuilder4 = documentBuilder5;
                                                    z4 = m6233;
                                                }
                                            }
                                            zipInputStream.closeEntry();
                                            num9 = num2;
                                            inputStreamReader = inputStreamReader2;
                                            weVar2 = weVar;
                                            backupImporter$ImportResult2 = m6233;
                                            num10 = num7;
                                            bArr2 = bArr3;
                                            m6233 = z;
                                            zfVar2 = zfVar;
                                            num = num15;
                                            num12 = num3;
                                            newDocumentBuilder = documentBuilder4;
                                            str7 = str5;
                                            num11 = num4;
                                            z6 = false;
                                        } catch (Throwable th26) {
                                            th = th26;
                                            if (!TextUtils.isEmpty(str)) {
                                            }
                                            throw th;
                                        }
                                        num7 = num10;
                                        zipInputStream = zipInputStream2;
                                        str5 = str10;
                                        num4 = num16;
                                        num2 = num14;
                                        num3 = num17;
                                        zfVar = zfVar2;
                                        m6233 = z4;
                                    }
                                }
                            } catch (Throwable th27) {
                                th = th27;
                                context2 = context;
                                z = m6233;
                                documentBuilder4 = newDocumentBuilder;
                                m6233 = backupImporter$ImportResult2;
                                if (!TextUtils.isEmpty(str)) {
                                }
                                throw th;
                            }
                        } catch (Throwable th28) {
                            th = th28;
                            context2 = context;
                            z = m6233 == true ? 1 : 0;
                            documentBuilder4 = newDocumentBuilder;
                            m6233 = backupImporter$ImportResult2;
                            zipInputStream = null;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            throw th;
                        }
                    } catch (Throwable th29) {
                        th = th29;
                    }
                } else {
                    BackupImporter$ImportResult backupImporter$ImportResult3 = backupImporter$ImportResult2;
                    try {
                        FileInputStream m7012 = lx0Var2.m7012();
                        documentBuilder3 = newDocumentBuilder;
                        try {
                            try {
                                m9152(context2, historyDatabase, documentBuilder3, vfVar2, m7012, null, list, backupImporter$ImportResult3, weVar);
                                m7012.close();
                                str3 = "";
                                m6233 = backupImporter$ImportResult3;
                            } finally {
                            }
                        } catch (Throwable th30) {
                            th = th30;
                            documentBuilder2 = documentBuilder3;
                            vfVar = vfVar2;
                            if (documentBuilder2 != null) {
                                try {
                                    documentBuilder2.reset();
                                } catch (Throwable unused10) {
                                }
                            }
                            if (vfVar != null) {
                                try {
                                    vfVar.close();
                                } catch (Throwable unused11) {
                                }
                            }
                            m7897 = d43.m4567(context2).m7897();
                            if (!d43.m4749(m7897)) {
                                new lx0(m7897).m7027();
                            }
                            rz0.m9049();
                            throw th;
                        }
                    } catch (Throwable th31) {
                        th = th31;
                        documentBuilder3 = newDocumentBuilder;
                    }
                }
            } catch (Throwable unused12) {
            }
            if (weVar.isCancelled()) {
                throw new e2();
            }
            tf m9682 = vfVar2.m9682(context2);
            z5 = m6233.f18086;
            m6233.f18086 = m9682.m9324() | z5;
            m6233.f18088 = true;
            m6233.f18089 = str3;
            if (documentBuilder3 != null) {
                try {
                    documentBuilder3.reset();
                } catch (Throwable unused13) {
                }
            }
            try {
                vfVar2.close();
            } catch (Throwable unused14) {
            }
            String m78973 = d43.m4567(context2).m7897();
            if (!d43.m4749(m78973)) {
                lx0Var3 = new lx0(m78973);
                m6233 = m6233;
                lx0Var3.m7027();
            }
            rz0.m9049();
            return m6233;
        } catch (Throwable th32) {
            th = th32;
            vfVar = vfVar2;
            documentBuilder2 = documentBuilder4;
            if (documentBuilder2 != null) {
            }
            if (vfVar != null) {
            }
            m7897 = d43.m4567(context2).m7897();
            if (!d43.m4749(m7897)) {
            }
            rz0.m9049();
            throw th;
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m9148(Element element, String str, int i2) {
        NodeList elementsByTagName = element.getElementsByTagName(str);
        return (elementsByTagName == null || elementsByTagName.getLength() <= 0) ? i2 : d43.m4499(i2, elementsByTagName.item(0).getTextContent());
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static long m9149(Element element, String str, long j) {
        NodeList elementsByTagName = element.getElementsByTagName(str);
        return (elementsByTagName == null || elementsByTagName.getLength() <= 0) ? j : d43.m4247(elementsByTagName.item(0).getTextContent(), j);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m9150(ArrayList arrayList, String str) {
        if (!TextUtils.isEmpty(str)) {
            String trim = str.trim();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!TextUtils.isEmpty(str2) && d43.m4204(trim, str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m9151(lx0 lx0Var, boolean z, String str, we weVar) {
        FileInputStream m7012 = lx0Var.m7012();
        try {
            ZipInputStream zipInputStream = new ZipInputStream(z ? jc.m6236(m7012, str) : m7012);
            try {
                byte[] bArr = new byte[8192];
                boolean z2 = false;
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        zipInputStream.close();
                        if (m7012 != null) {
                            m7012.close();
                        }
                        if (weVar.isCancelled()) {
                            throw new Exception();
                        }
                        return z2;
                    }
                    if (weVar.isCancelled()) {
                        throw new Exception();
                    }
                    zf.m10352(nextEntry.getName());
                    if ("browser_passwords.json".equals(nextEntry.getName())) {
                        List<PasswordTsvCodec.Record> read = PasswordJsonCodec.read(zipInputStream);
                        z2 |= !read.isEmpty();
                        read.clear();
                    } else {
                        while (zipInputStream.read(bArr) != -1) {
                            if (weVar.isCancelled()) {
                                throw new Exception();
                            }
                        }
                    }
                    zipInputStream.closeEntry();
                }
            } finally {
            }
        } catch (Throwable th) {
            if (m7012 != null) {
                try {
                    m7012.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x027b A[LOOP:3: B:98:0x0275->B:100:0x027b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0384 A[LOOP:4: B:130:0x037e->B:132:0x0384, LOOP_END] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m9152(Context context, HistoryDatabase historyDatabase, DocumentBuilder documentBuilder, vf vfVar, InputStream inputStream, String str, List list, BackupImporter$ImportResult backupImporter$ImportResult, we weVar) {
        Object obj;
        Map map;
        int i2;
        Object obj2;
        Set<String> set;
        Map map2;
        List<WebArchive> list2;
        List list3;
        HistoryDatabase historyDatabase2;
        List<BookMarkItem> list4;
        Iterator it;
        Map map3;
        backupImporter$ImportResult.f18091 = false;
        if (inputStream == null) {
            throw new Exception(context.getString(R.string.invalid_file));
        }
        try {
            Map map4 = (Map) d43.f4186.m10089(new zc(new Base64InputStream(inputStream, 2), weVar), new ad().getType());
            if (map4 == null) {
                throw new Exception(context.getString(R.string.invalid_file));
            }
            Object remove = map4.remove("key_downloads");
            Object remove2 = map4.remove("key_bookmarks");
            Object remove3 = map4.remove("key_history");
            map4.remove("key_last_saved_tabs");
            Object remove4 = map4.remove("key_last_saved_tabs_2");
            Object remove5 = map4.remove("key_passwords");
            Object remove6 = map4.remove("key_saved_pages");
            if (TextUtils.isEmpty(str)) {
                remove6 = null;
            }
            Object remove7 = map4.remove("key_domain_part_limit");
            Object remove8 = map4.remove("key_website_limit");
            Object remove9 = map4.remove("key_drm_video_play_response");
            Object remove10 = map4.remove("key_disable_context_menu_response");
            if (list.contains(0)) {
                nx0 m4566 = d43.m4566(context);
                obj = remove9;
                ((p7) m4566.f10423).getClass();
                Iterator it2 = map4.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (entry.getValue() != null) {
                        it = it2;
                        map3 = map4;
                        m4566.m7590((String) entry.getKey(), entry.getValue().toString());
                    } else {
                        it = it2;
                        map3 = map4;
                    }
                    map4 = map3;
                    it2 = it;
                }
                map = map4;
                m4566.m7609("server_check_day");
                m4566.m7609("idmp_show_icon_diag");
                ((p7) m4566.f10423).getClass();
                i2 = 1;
                d43.m4561(context, true);
                backupImporter$ImportResult.f18091 = true;
                rz0.m9059(context, null);
            } else {
                obj = remove9;
                map = map4;
                i2 = 1;
            }
            if (list.contains(Integer.valueOf(i2)) && (remove instanceof List)) {
                List list5 = (List) remove;
                Iterator it3 = list5.iterator();
                while (it3.hasNext()) {
                    String str2 = (String) it3.next();
                    if (weVar.isCancelled()) {
                        throw new Exception();
                    }
                    s80 m9144 = m9144(context, documentBuilder, str2);
                    Iterator it4 = it3;
                    if (m9144 != null) {
                        vfVar.m9689(1, new bi1(m9144, 7));
                        m9144.m9109();
                    }
                    it3 = it4;
                }
                list5.clear();
                backupImporter$ImportResult.f18090 = true;
            }
            if (list.contains(2) && !d43.m4747(remove2) && (list4 = (List) d43.f4186.O(remove2.toString(), new bd().getType())) != null) {
                BrowserApp.getAppComponent().bookmarkManager().restoreBookmarks(context, list4);
                backupImporter$ImportResult.f18091 = true;
            }
            if (list.contains(3) && !d43.m4747(remove3)) {
                List<HistoryRecord> list6 = (List) ((y92) p7.m8078().f11545).O(remove3.toString(), new cd().getType());
                if (list6 != null) {
                    boolean beginTransaction = historyDatabase.beginTransaction();
                    try {
                        for (HistoryRecord historyRecord : list6) {
                            String url = historyRecord.getUrl();
                            String title = historyRecord.getTitle();
                            Object obj3 = remove8;
                            long modifiedDate = historyRecord.getModifiedDate();
                            historyDatabase2 = historyDatabase;
                            try {
                                historyDatabase2.visitHistoryItem(url, title, modifiedDate);
                                remove8 = obj3;
                            } catch (Throwable th) {
                                th = th;
                                if (beginTransaction) {
                                    historyDatabase2.endTransaction();
                                }
                                throw th;
                            }
                        }
                        historyDatabase2 = historyDatabase;
                        obj2 = remove8;
                        if (beginTransaction) {
                            historyDatabase2.setTransactionSuccessful();
                            historyDatabase2.endTransaction();
                        }
                        if (list.contains(4) && !d43.m4747(remove4) && (list3 = (List) d43.f4186.O(remove4.toString(), new dd().getType())) != null) {
                            vfVar.m9690(list3);
                        }
                        if (list.contains(5) && !d43.m4747(remove5)) {
                            vfVar.m9678((List) d43.f4186.O(remove5.toString(), new ed().getType()));
                        }
                        int i3 = 6;
                        if (list.contains(6) && !d43.m4747(remove6) && (list2 = (List) d43.f4186.O(remove6.toString(), new fd().getType())) != null && !list2.isEmpty()) {
                            vfVar.m9689(7, null);
                            for (WebArchive webArchive : list2) {
                                String path = webArchive.getPath();
                                zf.m10352(path);
                                String icon_path = webArchive.getIcon_path();
                                zf.m10352(icon_path);
                                StringBuilder m5294 = f30.m5294(str, "/");
                                m5294.append(m9142(path));
                                webArchive.setPath(m5294.toString());
                                webArchive.setIcon_path(str + "/" + icon_path);
                                vfVar.m9686();
                                vfVar.m9689(8, new m1(webArchive, path, icon_path, i3));
                            }
                        }
                        if (list.contains(7) && !d43.m4747(remove7)) {
                            vfVar.m9679((List) d43.f4186.O(remove7.toString(), new gd().getType()));
                        }
                        if (list.contains(8) && !d43.m4747(obj2)) {
                            vfVar.m9685((List) d43.f4186.O(obj2.toString(), new hd().getType()));
                        }
                        if (list.contains(10) && !d43.m4747(obj) && (map2 = (Map) d43.f4186.O(obj.toString(), new jd().getType())) != null && map2.size() > 0) {
                            vfVar.m9677(map2);
                            backupImporter$ImportResult.f18085 = true;
                        }
                        if (list.contains(11) && !d43.m4747(remove10) && (set = (Set) d43.f4186.O(remove10.toString(), new kd().getType())) != null && set.size() > 0) {
                            for (String str3 : set) {
                                vfVar.m9686();
                                vfVar.m9689(18, new mf(str3, 1));
                            }
                            backupImporter$ImportResult.f18085 = true;
                        }
                        map.clear();
                    } catch (Throwable th2) {
                        th = th2;
                        historyDatabase2 = historyDatabase;
                    }
                }
            }
            obj2 = remove8;
            if (list.contains(4)) {
                vfVar.m9690(list3);
            }
            if (list.contains(5)) {
                vfVar.m9678((List) d43.f4186.O(remove5.toString(), new ed().getType()));
            }
            int i32 = 6;
            if (list.contains(6)) {
                vfVar.m9689(7, null);
                while (r2.hasNext()) {
                }
            }
            if (list.contains(7)) {
                vfVar.m9679((List) d43.f4186.O(remove7.toString(), new gd().getType()));
            }
            if (list.contains(8)) {
                vfVar.m9685((List) d43.f4186.O(obj2.toString(), new hd().getType()));
            }
            if (list.contains(10)) {
                vfVar.m9677(map2);
                backupImporter$ImportResult.f18085 = true;
            }
            if (list.contains(11)) {
                while (r0.hasNext()) {
                }
                backupImporter$ImportResult.f18085 = true;
            }
            map.clear();
        } catch (Exception e) {
            if (!weVar.isCancelled()) {
                throw e;
            }
            throw new Exception();
        }
    }
}
