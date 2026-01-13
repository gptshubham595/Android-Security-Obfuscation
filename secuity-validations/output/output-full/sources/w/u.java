package w;

import java.util.ArrayList;
import v.e2;
import v.f2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final u f3622c = new u(1, 0, 2);

    @Override // w.i0
    public final void a(k0 k0Var, v.c cVar, f2 f2Var, d0.l lVar, j0 j0Var) {
        v.a aVar;
        int iC;
        int iA = k0Var.a(0);
        if (f2Var.f3210n != 0) {
            v.s.c("Cannot move a group while inserting");
        }
        if (iA < 0) {
            v.s.c("Parameter offset is out of bounds");
        }
        if (iA == 0) {
            return;
        }
        int i4 = f2Var.f3216t;
        int i5 = f2Var.f3218v;
        int i6 = f2Var.f3217u;
        int i7 = i4;
        while (iA > 0) {
            i7 += f2Var.f3198b[(f2Var.r(i7) * 5) + 3];
            if (i7 > i6) {
                v.s.c("Parameter offset is out of bounds");
            }
            iA--;
        }
        int i8 = f2Var.f3198b[(f2Var.r(i7) * 5) + 3];
        int iG = f2Var.g(f2Var.f3198b, f2Var.r(f2Var.f3216t));
        int iG2 = f2Var.g(f2Var.f3198b, f2Var.r(i7));
        int i9 = i7 + i8;
        int iG3 = f2Var.g(f2Var.f3198b, f2Var.r(i9));
        int i10 = iG3 - iG2;
        f2Var.w(i10, Math.max(f2Var.f3216t - 1, 0));
        f2Var.v(i8);
        int[] iArr = f2Var.f3198b;
        int iR = f2Var.r(i9) * 5;
        e3.l.N(iArr, iArr, f2Var.r(i4) * 5, iR, (i8 * 5) + iR);
        if (i10 > 0) {
            Object[] objArr = f2Var.f3199c;
            int iH = f2Var.h(iG2 + i10);
            System.arraycopy(objArr, iH, objArr, iG, f2Var.h(iG3 + i10) - iH);
        }
        int i11 = iG2 + i10;
        int i12 = i11 - iG;
        int i13 = f2Var.f3207k;
        int i14 = f2Var.f3208l;
        int length = f2Var.f3199c.length;
        int i15 = f2Var.f3209m;
        int i16 = i4 + i8;
        int i17 = i4;
        while (i17 < i16) {
            int iR2 = f2Var.r(i17);
            int i18 = i12;
            int[] iArr2 = iArr;
            iArr2[(iR2 * 5) + 4] = f2.i(f2.i(f2Var.g(iArr, iR2) - i18, i15 < iR2 ? 0 : i13, i14, length), f2Var.f3207k, f2Var.f3208l, f2Var.f3199c.length);
            i17++;
            i12 = i18;
            iArr = iArr2;
            i13 = i13;
        }
        int i19 = i9 + i8;
        int iP = f2Var.p();
        int iB = e2.b(f2Var.f3200d, i9, iP);
        ArrayList arrayList = new ArrayList();
        if (iB >= 0) {
            while (iB < f2Var.f3200d.size() && (iC = f2Var.c((aVar = (v.a) f2Var.f3200d.get(iB)))) >= i9 && iC < i19) {
                arrayList.add(aVar);
            }
        }
        int i20 = i4 - i9;
        int size = arrayList.size();
        for (int i21 = 0; i21 < size; i21++) {
            v.a aVar2 = (v.a) arrayList.get(i21);
            int iC2 = f2Var.c(aVar2) + i20;
            if (iC2 >= f2Var.f3203g) {
                aVar2.f3132a = -(iP - iC2);
            } else {
                aVar2.f3132a = iC2;
            }
            f2Var.f3200d.add(e2.b(f2Var.f3200d, iC2, iP), aVar2);
        }
        if (f2Var.H(i9, i8)) {
            v.s.c("Unexpectedly removed anchors");
        }
        f2Var.m(i5, f2Var.f3217u, i4);
        if (i10 > 0) {
            f2Var.I(i11, i10, i9 - 1);
        }
    }
}
