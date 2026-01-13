package a0;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends e3.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15d;

    /* renamed from: e, reason: collision with root package name */
    public final d0.i f16e;

    public /* synthetic */ f(int i4, d0.i iVar) {
        this.f15d = i4;
        this.f16e = iVar;
    }

    @Override // e3.h
    public final int a() {
        switch (this.f15d) {
            case 0:
                d0.i iVar = this.f16e;
                iVar.getClass();
                return iVar.f1029h;
            default:
                d0.i iVar2 = this.f16e;
                iVar2.getClass();
                return iVar2.f1029h;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f15d) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f15d) {
            case 0:
                this.f16e.clear();
                break;
            default:
                this.f16e.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f15d) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                d0.i iVar = this.f16e;
                Object obj2 = iVar.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && iVar.containsKey(entry.getKey());
            default:
                return this.f16e.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f15d) {
            case 0:
                return new g(this.f16e);
            default:
                o[] oVarArr = new o[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    oVarArr[i4] = new p(1);
                }
                return new h(this.f16e, oVarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f15d) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.f16e.remove(entry.getKey(), entry.getValue());
            default:
                d0.i iVar = this.f16e;
                if (!iVar.containsKey(obj)) {
                    return false;
                }
                iVar.remove(obj);
                return true;
        }
    }
}
