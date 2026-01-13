package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class x0 {
    private static final void b(x xVar, p pVar) {
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < xVar.c()) {
            int i8 = i5 + 2;
            int iB = xVar.b(i5) - xVar.b(i8);
            int iB2 = xVar.b(i5 + 1) - xVar.b(i8);
            int iB3 = xVar.b(i8);
            i5 += 3;
            while (i6 < iB) {
                pVar.b(i7, i6);
                i6++;
            }
            while (i7 < iB2) {
                pVar.e(i7);
                i7++;
            }
            while (true) {
                int i9 = iB3 - 1;
                if (iB3 > 0) {
                    pVar.d(i6, i7);
                    i6++;
                    i7++;
                    iB3 = i9;
                }
            }
        }
    }

    private static final boolean c(int i5, int i6, int i7, int i8, p pVar, int[] iArr, int[] iArr2, int i9, int[] iArr3) {
        int iB;
        int i10;
        int i11;
        int i12 = (i6 - i5) - (i8 - i7);
        boolean z4 = (i12 & 1) == 0;
        int i13 = -i9;
        for (int i14 = i13; i14 <= i9; i14 += 2) {
            if (i14 == i13 || (i14 != i9 && f.b(iArr2, i14 + 1) < f.b(iArr2, i14 - 1))) {
                iB = f.b(iArr2, i14 + 1);
                i10 = iB;
            } else {
                iB = f.b(iArr2, i14 - 1);
                i10 = iB - 1;
            }
            int i15 = i8 - ((i6 - i10) - i14);
            int i16 = ((i9 != 0 ? 1 : 0) & (i10 == iB ? 1 : 0)) + i15;
            while (i10 > i5 && i15 > i7) {
                if (!pVar.c(i10 - 1, i15 - 1)) {
                    break;
                }
                i10--;
                i15--;
            }
            f.d(iArr2, i14, i10);
            if (z4 && (i11 = i12 - i14) >= i13 && i11 <= i9) {
                if (f.b(iArr, i11) >= i10) {
                    f(i10, i15, iB, i16, true, iArr3);
                    return true;
                }
            }
        }
        return false;
    }

    private static final x d(int i5, int i6, p pVar) {
        char c5 = 1;
        int i7 = ((i5 + i6) + 1) / 2;
        x xVar = new x(i7 * 3);
        x xVar2 = new x(i7 * 4);
        xVar2.h(0, i5, 0, i6);
        int i8 = (i7 * 2) + 1;
        int[] iArrA = f.a(new int[i8]);
        int[] iArrA2 = f.a(new int[i8]);
        int[] iArrB = w1.b(new int[5]);
        while (xVar2.d()) {
            int iF = xVar2.f();
            int iF2 = xVar2.f();
            int iF3 = xVar2.f();
            int iF4 = xVar2.f();
            int[] iArr = iArrB;
            if (h(iF4, iF3, iF2, iF, pVar, iArrA, iArrA2, iArrB)) {
                char c6 = c5;
                if (Math.min(iArr[2] - iArr[0], iArr[3] - iArr[c5]) > 0) {
                    w1.a(iArr, xVar);
                }
                xVar2.h(iF4, iArr[0], iF2, iArr[c6]);
                xVar2.h(iArr[2], iF3, iArr[3], iF);
                iArrB = iArr;
                c5 = c6;
            } else {
                iArrB = iArr;
            }
        }
        xVar.k();
        xVar.g(i5, i6, 0);
        return xVar;
    }

    public static final void e(int i5, int i6, p pVar) {
        b(d(i5, i6, pVar), pVar);
    }

    public static final void f(int i5, int i6, int i7, int i8, boolean z4, int[] iArr) {
        if (iArr.length < 5) {
            return;
        }
        iArr[0] = i5;
        iArr[1] = i6;
        iArr[2] = i7;
        iArr[3] = i8;
        iArr[4] = z4 ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    private static final boolean g(int i5, int i6, int i7, int i8, p pVar, int[] iArr, int[] iArr2, int i9, int[] iArr3) {
        int iB;
        int i10;
        ?? r16;
        int i11 = (i6 - i5) - (i8 - i7);
        int i12 = 1;
        boolean z4 = (Math.abs(i11) & 1) == 1;
        int i13 = -i9;
        int i14 = i13;
        while (i14 <= i9) {
            if (i14 == i13 || (i14 != i9 && f.b(iArr, i14 + 1) > f.b(iArr, i14 - 1))) {
                iB = f.b(iArr, i14 + 1);
                i10 = iB;
            } else {
                iB = f.b(iArr, i14 - 1);
                i10 = iB + 1;
            }
            int i15 = (i7 + (i10 - i5)) - i14;
            int i16 = i15 - ((i9 != 0 ? i12 : 0) & (i10 == iB ? i12 : 0));
            while (i10 < i6 && i15 < i8) {
                if (!pVar.c(i10, i15)) {
                    break;
                }
                i10++;
                i15++;
            }
            f.d(iArr, i14, i10);
            if (z4) {
                int i17 = i11 - i14;
                r16 = i12;
                r16 = r16;
                if (i17 >= i13 + 1) {
                    r16 = r16;
                    if (i17 <= i9 - 1) {
                        if (f.b(iArr2, i17) <= i10) {
                            f(iB, i16, i10, i15, false, iArr3);
                            return r16;
                        }
                    }
                }
                i14 += 2;
                i12 = r16;
            } else {
                r16 = i12;
            }
            i14 += 2;
            i12 = r16;
        }
        return false;
    }

    private static final boolean h(int i5, int i6, int i7, int i8, p pVar, int[] iArr, int[] iArr2, int[] iArr3) {
        int i9 = i6 - i5;
        int i10 = i8 - i7;
        if (i9 >= 1 && i10 >= 1) {
            int i11 = ((i9 + i10) + 1) / 2;
            int[] iArr4 = iArr;
            f.d(iArr4, 1, i5);
            int[] iArr5 = iArr2;
            f.d(iArr5, 1, i6);
            int i12 = 0;
            while (i12 < i11) {
                if (g(i5, i6, i7, i8, pVar, iArr4, iArr5, i12, iArr3) || c(i5, i6, i7, i8, pVar, iArr, iArr2, i12, iArr3)) {
                    return true;
                }
                i12++;
                iArr4 = iArr;
                iArr5 = iArr2;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(int[] iArr, int i5, int i6) {
        int i7 = iArr[i5];
        iArr[i5] = iArr[i6];
        iArr[i6] = i7;
    }
}
