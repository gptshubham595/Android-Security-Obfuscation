package i;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d implements Iterator, Map.Entry {

    /* renamed from: d, reason: collision with root package name */
    public int f1481d;

    /* renamed from: e, reason: collision with root package name */
    public int f1482e = -1;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1483f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f1484g;

    public d(f fVar) {
        this.f1484g = fVar;
        this.f1481d = fVar.f1558f - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f1483f) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i4 = this.f1482e;
        f fVar = this.f1484g;
        return p3.g.a(key, fVar.e(i4)) && p3.g.a(entry.getValue(), fVar.h(this.f1482e));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f1483f) {
            return this.f1484g.e(this.f1482e);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f1483f) {
            return this.f1484g.h(this.f1482e);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1482e < this.f1481d;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f1483f) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i4 = this.f1482e;
        f fVar = this.f1484g;
        Object objE = fVar.e(i4);
        Object objH = fVar.h(this.f1482e);
        return (objE == null ? 0 : objE.hashCode()) ^ (objH != null ? objH.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f1482e++;
        this.f1483f = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f1483f) {
            throw new IllegalStateException();
        }
        this.f1484g.f(this.f1482e);
        this.f1482e--;
        this.f1481d--;
        this.f1483f = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f1483f) {
            return this.f1484g.g(this.f1482e, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
