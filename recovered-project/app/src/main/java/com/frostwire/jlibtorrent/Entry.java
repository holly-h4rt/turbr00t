package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.entry;
import com.frostwire.jlibtorrent.swig.entry_vector;
import com.frostwire.jlibtorrent.swig.string_entry_map;
import java.io.File;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Entry {
    private final entry e;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class EntryList extends AbstractList<Entry> {
        private final entry_vector v;

        public EntryList(entry_vector entry_vectorVar) {
            this.v = entry_vectorVar;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Entry entry) {
            this.v.add(entry.swig());
            return true;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.v.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public Entry get(int i2) {
            return new Entry(this.v.get(i2));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.v.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.v.size();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class EntryMap extends AbstractMap<String, Entry> {
        private final string_entry_map m;

        public EntryMap(string_entry_map string_entry_mapVar) {
            this.m = string_entry_mapVar;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.m.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.m.containsKey(obj.toString());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<String, Entry>> entrySet() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Entry get(Object obj) {
            if (this.m.containsKey(obj.toString())) {
                return new Entry(this.m.get((Object) obj.toString()));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.m.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<String> keySet() {
            return this.m.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Entry put(String str, Entry entry) {
            Entry entry2 = get((Object) str);
            this.m.put(str, entry.swig());
            return entry2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.m.size();
        }
    }

    public Entry(long j) {
        this(new entry(j));
    }

    public Entry(entry entryVar) {
        this.e = entryVar;
    }

    public Entry(String str) {
        this(new entry(str));
    }

    public static Entry bdecode(File file) {
        return bdecode(Files.bytes(file));
    }

    public static Entry bdecode(byte[] bArr) {
        return new Entry(entry.bdecode(Vectors.bytes2byte_vector(bArr)));
    }

    public static Entry fromList(List<?> list) {
        entry entryVar;
        Entry entry;
        entry entryVar2;
        entry entryVar3 = new entry(entry.data_type.list_t);
        entry_vector list2 = entryVar3.list();
        for (Object obj : list) {
            if (obj instanceof String) {
                entryVar = new entry((String) obj);
            } else if (obj instanceof Integer) {
                entryVar = new entry(((Integer) obj).intValue());
            } else {
                if (obj instanceof Entry) {
                    entry = (Entry) obj;
                } else if (obj instanceof entry) {
                    entryVar2 = (entry) obj;
                    list2.add(entryVar2);
                } else if (obj instanceof List) {
                    entry = fromList((List) obj);
                } else if (obj instanceof Map) {
                    entry = fromMap((Map) obj);
                } else {
                    entryVar = new entry(obj.toString());
                }
                entryVar2 = entry.swig();
                list2.add(entryVar2);
            }
            list2.add(entryVar);
        }
        return new Entry(entryVar3);
    }

    public static Entry fromMap(Map<String, ?> map) {
        entry entryVar;
        Entry entry;
        entry entryVar2;
        entry entryVar3 = new entry(entry.data_type.dictionary_t);
        string_entry_map dict = entryVar3.dict();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                entryVar = new entry((String) obj);
            } else if (obj instanceof Integer) {
                entryVar = new entry(((Integer) obj).intValue());
            } else {
                if (obj instanceof Entry) {
                    entry = (Entry) obj;
                } else if (obj instanceof entry) {
                    entryVar2 = (entry) obj;
                    dict.put(str, entryVar2);
                } else if (obj instanceof List) {
                    entry = fromList((List) obj);
                } else if (obj instanceof Map) {
                    entry = fromMap((Map) obj);
                } else {
                    entryVar = new entry(obj.toString());
                }
                entryVar2 = entry.swig();
                dict.put(str, entryVar2);
            }
            dict.put(str, entryVar);
        }
        return new Entry(entryVar3);
    }

    public byte[] bencode() {
        return Vectors.byte_vector2bytes(this.e.bencode());
    }

    public Map<String, Entry> dictionary() {
        return new EntryMap(this.e.dict());
    }

    public long integer() {
        return this.e.integer();
    }

    public List<Entry> list() {
        return new EntryList(this.e.list());
    }

    public String string() {
        return this.e.string();
    }

    public entry swig() {
        return this.e;
    }

    public String toString() {
        return this.e.to_string();
    }
}
