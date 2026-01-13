package m2;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public int f2212a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final t f2213b;

    /* renamed from: c, reason: collision with root package name */
    public t f2214c;

    /* renamed from: d, reason: collision with root package name */
    public t f2215d;

    /* renamed from: e, reason: collision with root package name */
    public int f2216e;

    /* renamed from: f, reason: collision with root package name */
    public int f2217f;

    public q(t tVar) {
        this.f2213b = tVar;
        this.f2214c = tVar;
    }

    public final void a() {
        this.f2212a = 1;
        this.f2214c = this.f2213b;
        this.f2217f = 0;
    }

    public final boolean b() {
        n2.a aVarB = this.f2214c.f2231b.b();
        int iA = aVarB.a(6);
        return !(iA == 0 || ((ByteBuffer) aVarB.f1282g).get(iA + aVarB.f1279d) == 0) || this.f2216e == 65039;
    }
}
