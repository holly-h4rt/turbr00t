package com.dropbox.core.util;

import i.jk;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class Collector<E, L> {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ArrayListCollector<E> extends Collector<E, ArrayList<E>> {
        private ArrayList<E> list = new ArrayList<>();

        @Override // com.dropbox.core.util.Collector
        public void add(E e) {
            ArrayList<E> arrayList = this.list;
            if (arrayList != null) {
                arrayList.add(e);
            } else {
                jk.m6318("already called finish()");
            }
        }

        @Override // com.dropbox.core.util.Collector
        public ArrayList<E> finish() {
            ArrayList<E> arrayList = this.list;
            if (arrayList != null) {
                this.list = null;
                return arrayList;
            }
            jk.m6318("already called finish()");
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class NullSkipper<E, L> extends Collector<E, L> {
        private final Collector<E, L> underlying;

        public NullSkipper(Collector<E, L> collector) {
            this.underlying = collector;
        }

        public static <E, L> Collector<E, L> mk(Collector<E, L> collector) {
            return new NullSkipper(collector);
        }

        @Override // com.dropbox.core.util.Collector
        public void add(E e) {
            if (e != null) {
                this.underlying.add(e);
            }
        }

        @Override // com.dropbox.core.util.Collector
        public L finish() {
            return this.underlying.finish();
        }
    }

    public abstract void add(E e);

    public abstract L finish();
}
