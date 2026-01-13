package p0;

import b1.m;
import f0.a0;
import w1.i;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b implements d {

    /* renamed from: d, reason: collision with root package name */
    public final a f2496d;

    /* renamed from: e, reason: collision with root package name */
    public final m f2497e;

    /* renamed from: f, reason: collision with root package name */
    public a0 f2498f;

    /* renamed from: g, reason: collision with root package name */
    public a0 f2499g;

    public b() {
        a aVar = new a();
        aVar.f2492a = c.f2500a;
        aVar.f2493b = i.f3639d;
        aVar.f2494c = e.f2501a;
        aVar.f2495d = 0L;
        this.f2496d = aVar;
        m mVar = new m();
        mVar.f451c = this;
        mVar.f449a = new a1.d(12, mVar);
        this.f2497e = mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static f0.a0 a(p0.b r7, long r8, p0.c r10, int r11) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.b.a(p0.b, long, p0.c, int):f0.a0");
    }

    @Override // p0.d
    public final m A() {
        return this.f2497e;
    }

    @Override // w1.c
    public final float i() {
        return this.f2496d.f2492a.i();
    }

    @Override // w1.c
    public final float l() {
        return this.f2496d.f2492a.l();
    }

    @Override // p0.d
    public final void t(long j4, long j5, long j6, c cVar, int i4) {
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        this.f2496d.f2494c.j(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i5) + Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat((int) (j6 & 4294967295L)) + Float.intBitsToFloat(i6), a(this, j4, cVar, i4));
    }
}
