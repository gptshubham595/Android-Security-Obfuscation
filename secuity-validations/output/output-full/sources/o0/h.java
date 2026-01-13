package o0;

import i.v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final v f2378a;

    static {
        q qVar = d.f2366e;
        int i4 = qVar.f2361c;
        e eVar = new e(qVar, qVar, 1);
        int i5 = qVar.f2361c;
        l lVar = d.f2369h;
        int i6 = (lVar.f2361c << 6) | i5;
        g gVar = new g(qVar, lVar, 0);
        int i7 = (i5 << 6) | lVar.f2361c;
        g gVar2 = new g(lVar, qVar, 0);
        v vVar = i.m.f1551a;
        v vVar2 = new v();
        vVar2.g(i4 | (i4 << 6), eVar);
        vVar2.g(i6, gVar);
        vVar2.g(i7, gVar2);
        f2378a = vVar2;
    }
}
