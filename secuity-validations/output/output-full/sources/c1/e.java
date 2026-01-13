package c1;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends c {

    /* renamed from: e, reason: collision with root package name */
    public static e f708e;

    /* renamed from: f, reason: collision with root package name */
    public static final v1.j f709f = v1.j.f3539e;

    /* renamed from: g, reason: collision with root package name */
    public static final v1.j f710g = v1.j.f3538d;

    /* renamed from: c, reason: collision with root package name */
    public l1.d0 f711c;

    /* renamed from: d, reason: collision with root package name */
    public i1.m f712d;

    @Override // c1.c
    public final int[] a(int i4) {
        int iB;
        if (c().length() <= 0 || i4 >= c().length()) {
            return null;
        }
        try {
            i1.m mVar = this.f712d;
            if (mVar == null) {
                p3.g.i("node");
                throw null;
            }
            m0.c cVarG = mVar.g();
            int iRound = Math.round(cVarG.f2140d - cVarG.f2138b);
            if (i4 <= 0) {
                i4 = 0;
            }
            l1.d0 d0Var = this.f711c;
            if (d0Var == null) {
                p3.g.i("layoutResult");
                throw null;
            }
            int iA = d0Var.a(i4);
            l1.d0 d0Var2 = this.f711c;
            if (d0Var2 == null) {
                p3.g.i("layoutResult");
                throw null;
            }
            float fD = d0Var2.d(iA) + iRound;
            l1.d0 d0Var3 = this.f711c;
            if (d0Var3 == null) {
                p3.g.i("layoutResult");
                throw null;
            }
            if (d0Var3 == null) {
                p3.g.i("layoutResult");
                throw null;
            }
            if (fD < d0Var3.d(d0Var3.f1951b.f1187b - 1)) {
                l1.d0 d0Var4 = this.f711c;
                if (d0Var4 == null) {
                    p3.g.i("layoutResult");
                    throw null;
                }
                iB = d0Var4.b(fD);
            } else {
                l1.d0 d0Var5 = this.f711c;
                if (d0Var5 == null) {
                    p3.g.i("layoutResult");
                    throw null;
                }
                iB = d0Var5.f1951b.f1187b;
            }
            return b(i4, e(iB - 1, f710g) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // c1.c
    public final int[] d(int i4) {
        int iB;
        if (c().length() <= 0 || i4 <= 0) {
            return null;
        }
        try {
            i1.m mVar = this.f712d;
            if (mVar == null) {
                p3.g.i("node");
                throw null;
            }
            m0.c cVarG = mVar.g();
            int iRound = Math.round(cVarG.f2140d - cVarG.f2138b);
            int length = c().length();
            if (length <= i4) {
                i4 = length;
            }
            l1.d0 d0Var = this.f711c;
            if (d0Var == null) {
                p3.g.i("layoutResult");
                throw null;
            }
            int iA = d0Var.a(i4);
            l1.d0 d0Var2 = this.f711c;
            if (d0Var2 == null) {
                p3.g.i("layoutResult");
                throw null;
            }
            float fD = d0Var2.d(iA) - iRound;
            if (fD > 0.0f) {
                l1.d0 d0Var3 = this.f711c;
                if (d0Var3 == null) {
                    p3.g.i("layoutResult");
                    throw null;
                }
                iB = d0Var3.b(fD);
            } else {
                iB = 0;
            }
            if (i4 == c().length() && iB < iA) {
                iB++;
            }
            return b(e(iB, f709f), i4);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int e(int i4, v1.j jVar) {
        l1.d0 d0Var = this.f711c;
        if (d0Var == null) {
            p3.g.i("layoutResult");
            throw null;
        }
        int iC = d0Var.c(i4);
        l1.d0 d0Var2 = this.f711c;
        if (d0Var2 == null) {
            p3.g.i("layoutResult");
            throw null;
        }
        if (jVar != d0Var2.e(iC)) {
            l1.d0 d0Var3 = this.f711c;
            if (d0Var3 != null) {
                return d0Var3.c(i4);
            }
            p3.g.i("layoutResult");
            throw null;
        }
        l1.d0 d0Var4 = this.f711c;
        if (d0Var4 == null) {
            p3.g.i("layoutResult");
            throw null;
        }
        f0.k kVar = d0Var4.f1951b;
        kVar.b(i4);
        ArrayList arrayList = (ArrayList) kVar.f1190e;
        l1.a aVar = ((l1.n) arrayList.get(l1.y.d(i4, arrayList))).f1993a;
        return (aVar.f1927d.e(i4 - r6.f1996d) + r6.f1994b) - 1;
    }
}
