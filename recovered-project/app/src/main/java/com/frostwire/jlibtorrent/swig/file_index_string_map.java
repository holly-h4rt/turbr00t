package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class file_index_string_map extends AbstractMap<SWIGTYPE_p_libtorrent__file_index_t, String> {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Iterator {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        public Iterator(long j, boolean z) {
            this.swigCMemOwn = z;
            this.swigCPtr = j;
        }

        public static long getCPtr(Iterator iterator) {
            if (iterator == null) {
                return 0L;
            }
            return iterator.swigCPtr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SWIGTYPE_p_libtorrent__file_index_t getKey() {
            return new SWIGTYPE_p_libtorrent__file_index_t(libtorrent_jni.file_index_string_map_Iterator_getKey(this.swigCPtr, this), true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Iterator getNextUnchecked() {
            return new Iterator(libtorrent_jni.file_index_string_map_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getValue() {
            return libtorrent_jni.file_index_string_map_Iterator_getValue(this.swigCPtr, this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isNot(Iterator iterator) {
            return libtorrent_jni.file_index_string_map_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(String str) {
            libtorrent_jni.file_index_string_map_Iterator_setValue(this.swigCPtr, this, str);
        }

        public static long swigRelease(Iterator iterator) {
            if (iterator == null) {
                return 0L;
            }
            if (!iterator.swigCMemOwn) {
                jw0.m6363("Cannot release ownership as memory is not owned");
                return 0L;
            }
            long j = iterator.swigCPtr;
            iterator.swigCMemOwn = false;
            iterator.delete();
            return j;
        }

        public synchronized void delete() {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    libtorrent_jni.delete_file_index_string_map_Iterator(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public file_index_string_map() {
        this(libtorrent_jni.new_file_index_string_map__SWIG_0(), true);
    }

    public file_index_string_map(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public file_index_string_map(file_index_string_map file_index_string_mapVar) {
        this(libtorrent_jni.new_file_index_string_map__SWIG_1(getCPtr(file_index_string_mapVar), file_index_string_mapVar), true);
    }

    private Iterator begin() {
        return new Iterator(libtorrent_jni.file_index_string_map_begin(this.swigCPtr, this), true);
    }

    private boolean containsImpl(SWIGTYPE_p_libtorrent__file_index_t sWIGTYPE_p_libtorrent__file_index_t) {
        return libtorrent_jni.file_index_string_map_containsImpl(this.swigCPtr, this, SWIGTYPE_p_libtorrent__file_index_t.getCPtr(sWIGTYPE_p_libtorrent__file_index_t));
    }

    private Iterator end() {
        return new Iterator(libtorrent_jni.file_index_string_map_end(this.swigCPtr, this), true);
    }

    private Iterator find(SWIGTYPE_p_libtorrent__file_index_t sWIGTYPE_p_libtorrent__file_index_t) {
        return new Iterator(libtorrent_jni.file_index_string_map_find(this.swigCPtr, this, SWIGTYPE_p_libtorrent__file_index_t.getCPtr(sWIGTYPE_p_libtorrent__file_index_t)), true);
    }

    public static long getCPtr(file_index_string_map file_index_string_mapVar) {
        if (file_index_string_mapVar == null) {
            return 0L;
        }
        return file_index_string_mapVar.swigCPtr;
    }

    private void putUnchecked(SWIGTYPE_p_libtorrent__file_index_t sWIGTYPE_p_libtorrent__file_index_t, String str) {
        libtorrent_jni.file_index_string_map_putUnchecked(this.swigCPtr, this, SWIGTYPE_p_libtorrent__file_index_t.getCPtr(sWIGTYPE_p_libtorrent__file_index_t), str);
    }

    private void removeUnchecked(Iterator iterator) {
        libtorrent_jni.file_index_string_map_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    private int sizeImpl() {
        return libtorrent_jni.file_index_string_map_sizeImpl(this.swigCPtr, this);
    }

    public static long swigRelease(file_index_string_map file_index_string_mapVar) {
        if (file_index_string_mapVar == null) {
            return 0L;
        }
        if (!file_index_string_mapVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = file_index_string_mapVar.swigCPtr;
        file_index_string_mapVar.swigCMemOwn = false;
        file_index_string_mapVar.delete();
        return j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        libtorrent_jni.file_index_string_map_clear(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj instanceof SWIGTYPE_p_libtorrent__file_index_t) {
            return containsImpl((SWIGTYPE_p_libtorrent__file_index_t) obj);
        }
        return false;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_file_index_string_map(j);
            }
            this.swigCPtr = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.frostwire.jlibtorrent.swig.file_index_string_map$1] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<SWIGTYPE_p_libtorrent__file_index_t, String>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator end = end();
        for (Iterator begin = begin(); begin.isNot(end); begin = begin.getNextUnchecked()) {
            hashSet.add(new Map.Entry<SWIGTYPE_p_libtorrent__file_index_t, String>() { // from class: com.frostwire.jlibtorrent.swig.file_index_string_map.1
                private Iterator iterator;

                /* JADX INFO: Access modifiers changed from: private */
                public Map.Entry<SWIGTYPE_p_libtorrent__file_index_t, String> init(Iterator iterator) {
                    this.iterator = iterator;
                    return this;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Map.Entry
                public SWIGTYPE_p_libtorrent__file_index_t getKey() {
                    return this.iterator.getKey();
                }

                @Override // java.util.Map.Entry
                public String getValue() {
                    return this.iterator.getValue();
                }

                @Override // java.util.Map.Entry
                public String setValue(String str) {
                    String value = this.iterator.getValue();
                    this.iterator.setValue(str);
                    return value;
                }
            }.init(begin));
        }
        return hashSet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public String get(Object obj) {
        if (!(obj instanceof SWIGTYPE_p_libtorrent__file_index_t)) {
            return null;
        }
        Iterator find = find((SWIGTYPE_p_libtorrent__file_index_t) obj);
        if (find.isNot(end())) {
            return find.getValue();
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return libtorrent_jni.file_index_string_map_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public String put(SWIGTYPE_p_libtorrent__file_index_t sWIGTYPE_p_libtorrent__file_index_t, String str) {
        Iterator find = find(sWIGTYPE_p_libtorrent__file_index_t);
        if (!find.isNot(end())) {
            putUnchecked(sWIGTYPE_p_libtorrent__file_index_t, str);
            return null;
        }
        String value = find.getValue();
        find.setValue(str);
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public String remove(Object obj) {
        if (!(obj instanceof SWIGTYPE_p_libtorrent__file_index_t)) {
            return null;
        }
        Iterator find = find((SWIGTYPE_p_libtorrent__file_index_t) obj);
        if (!find.isNot(end())) {
            return null;
        }
        String value = find.getValue();
        removeUnchecked(find);
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return sizeImpl();
    }
}
