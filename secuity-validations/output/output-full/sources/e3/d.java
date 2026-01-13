package e3;

import java.util.RandomAccess;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends e implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public final e f1120d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1121e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1122f;

    public d(e eVar, int i4, int i5) {
        this.f1120d = eVar;
        this.f1121e = i4;
        r3.a.k(i4, i5, eVar.a());
        this.f1122f = i5 - i4;
    }

    @Override // e3.a
    public final int a() {
        return this.f1122f;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        int i5 = this.f1122f;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
        return this.f1120d.get(this.f1121e + i4);
    }
}
