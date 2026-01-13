package p3;

import j3.k;
import java.io.Serializable;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class c extends j3.b implements a, Serializable {

    /* renamed from: n, reason: collision with root package name */
    private final Enum[] f4140n;

    public c(Enum[] enumArr) {
        n.e(enumArr, "entries");
        this.f4140n = enumArr;
    }

    @Override // j3.a
    public int b() {
        return this.f4140n.length;
    }

    public boolean c(Enum r32) {
        n.e(r32, "element");
        return ((Enum) k.C(this.f4140n, r32.ordinal())) == r32;
    }

    @Override // j3.a, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return c((Enum) obj);
        }
        return false;
    }

    @Override // j3.b, java.util.List
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Enum get(int i5) {
        j3.b.f2941m.a(i5, this.f4140n.length);
        return this.f4140n[i5];
    }

    public int h(Enum r32) {
        n.e(r32, "element");
        int iOrdinal = r32.ordinal();
        if (((Enum) k.C(this.f4140n, iOrdinal)) == r32) {
            return iOrdinal;
        }
        return -1;
    }

    public int i(Enum r22) {
        n.e(r22, "element");
        return indexOf(r22);
    }

    @Override // j3.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return h((Enum) obj);
        }
        return -1;
    }

    @Override // j3.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return i((Enum) obj);
        }
        return -1;
    }
}
