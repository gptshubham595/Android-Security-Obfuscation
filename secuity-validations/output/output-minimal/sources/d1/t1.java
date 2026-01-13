package d1;

import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class t1 {

    /* renamed from: a, reason: collision with root package name */
    private int f1828a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.compose.ui.layout.r[] f1829b = new androidx.compose.ui.layout.r[32];

    /* renamed from: c, reason: collision with root package name */
    private float[] f1830c = new float[32];

    /* renamed from: d, reason: collision with root package name */
    private byte[] f1831d = new byte[32];

    /* renamed from: e, reason: collision with root package name */
    private i.n0 f1832e = i.z0.b();

    /* renamed from: f, reason: collision with root package name */
    private final i.n0 f1833f = i.z0.b();

    public final void a() {
        int i5 = this.f1828a;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f1829b[i6] = null;
            this.f1830c[i6] = Float.NaN;
            this.f1831d[i6] = 0;
        }
        this.f1828a = 0;
    }

    public final boolean b(androidx.compose.ui.layout.r rVar) {
        return j3.k.x(this.f1829b, rVar);
    }

    public final float c(androidx.compose.ui.layout.r rVar, float f5) {
        int iD = j3.k.D(this.f1829b, rVar);
        return iD < 0 ? f5 : this.f1830c[iD];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(boolean r23, d1.p0 r24, i.m0 r25) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.t1.d(boolean, d1.p0, i.m0):void");
    }

    public final void e(androidx.compose.ui.layout.r rVar, float f5) {
        int iD = j3.k.D(this.f1829b, rVar);
        if (iD >= 0) {
            float[] fArr = this.f1830c;
            if (fArr[iD] != f5) {
                fArr[iD] = f5;
                this.f1831d[iD] = 1;
                return;
            } else {
                byte[] bArr = this.f1831d;
                if (bArr[iD] == 2) {
                    bArr[iD] = 0;
                    return;
                }
                return;
            }
        }
        int i5 = this.f1828a;
        androidx.compose.ui.layout.r[] rVarArr = this.f1829b;
        if (i5 == rVarArr.length) {
            int i6 = i5 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(rVarArr, i6);
            v3.n.d(objArrCopyOf, "copyOf(...)");
            this.f1829b = (androidx.compose.ui.layout.r[]) objArrCopyOf;
            float[] fArrCopyOf = Arrays.copyOf(this.f1830c, i6);
            v3.n.d(fArrCopyOf, "copyOf(...)");
            this.f1830c = fArrCopyOf;
            byte[] bArrCopyOf = Arrays.copyOf(this.f1831d, i6);
            v3.n.d(bArrCopyOf, "copyOf(...)");
            this.f1831d = bArrCopyOf;
        }
        this.f1829b[i5] = rVar;
        this.f1831d[i5] = 3;
        this.f1830c[i5] = f5;
        this.f1828a++;
    }
}
