package b1;

import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o0 implements w1.c {

    /* renamed from: d, reason: collision with root package name */
    public boolean f477d;

    /* renamed from: e, reason: collision with root package name */
    public long f478e = 9223372034707292159L;

    /* renamed from: f, reason: collision with root package name */
    public long f479f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f480g;

    public o0(r0 r0Var) {
        this.f480g = r0Var;
    }

    public final void a(z0.j jVar, float f4) {
        r0 r0Var = this.f480g;
        y1 y1Var = r0Var.f505o;
        if (y1Var == null) {
            y1Var = new y1();
            r0Var.f505o = y1Var;
        }
        int iW = e3.l.W(y1Var.f573b, jVar);
        if (iW >= 0) {
            float[] fArr = y1Var.f574c;
            if (fArr[iW] != f4) {
                fArr[iW] = f4;
                y1Var.f575d[iW] = 1;
                return;
            } else {
                byte[] bArr = y1Var.f575d;
                if (bArr[iW] == 2) {
                    bArr[iW] = 0;
                    return;
                }
                return;
            }
        }
        int i4 = y1Var.f572a;
        z0.j[] jVarArr = y1Var.f573b;
        if (i4 == jVarArr.length) {
            int i5 = i4 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(jVarArr, i5);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            y1Var.f573b = (z0.j[]) objArrCopyOf;
            float[] fArrCopyOf = Arrays.copyOf(y1Var.f574c, i5);
            p3.g.d(fArrCopyOf, "copyOf(...)");
            y1Var.f574c = fArrCopyOf;
            byte[] bArrCopyOf = Arrays.copyOf(y1Var.f575d, i5);
            p3.g.d(bArrCopyOf, "copyOf(...)");
            y1Var.f575d = bArrCopyOf;
        }
        y1Var.f573b[i4] = jVar;
        y1Var.f575d[i4] = 3;
        y1Var.f574c[i4] = f4;
        y1Var.f572a++;
    }

    @Override // w1.c
    public final float i() {
        return this.f480g.i();
    }

    @Override // w1.c
    public final float l() {
        return this.f480g.l();
    }
}
