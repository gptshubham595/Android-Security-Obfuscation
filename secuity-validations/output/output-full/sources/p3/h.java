package p3;

import java.io.Serializable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class h implements e, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final int f2525d;

    public h(int i4) {
        this.f2525d = i4;
    }

    @Override // p3.e
    public final int c() {
        return this.f2525d;
    }

    public final String toString() {
        o.f2531a.getClass();
        String strA = p.a(this);
        g.d(strA, "renderLambdaToString(...)");
        return strA;
    }
}
