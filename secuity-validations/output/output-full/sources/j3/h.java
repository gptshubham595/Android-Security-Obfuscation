package j3;

import p3.o;
import p3.p;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class h extends g implements p3.e {

    /* renamed from: e, reason: collision with root package name */
    public final int f1849e;

    public h(h3.d dVar) {
        super(dVar);
        this.f1849e = 2;
    }

    @Override // p3.e
    public final int c() {
        return this.f1849e;
    }

    @Override // j3.a
    public final String toString() {
        if (this.f1843d != null) {
            return super.toString();
        }
        o.f2531a.getClass();
        String strA = p.a(this);
        p3.g.d(strA, "renderLambdaToString(...)");
        return strA;
    }
}
