package v;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f2 {

    /* renamed from: a, reason: collision with root package name */
    public final c2 f3197a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f3198b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f3199c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f3200d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f3201e;

    /* renamed from: f, reason: collision with root package name */
    public i.v f3202f;

    /* renamed from: g, reason: collision with root package name */
    public int f3203g;

    /* renamed from: h, reason: collision with root package name */
    public int f3204h;

    /* renamed from: i, reason: collision with root package name */
    public int f3205i;

    /* renamed from: j, reason: collision with root package name */
    public int f3206j;

    /* renamed from: k, reason: collision with root package name */
    public int f3207k;

    /* renamed from: l, reason: collision with root package name */
    public int f3208l;

    /* renamed from: m, reason: collision with root package name */
    public int f3209m;

    /* renamed from: n, reason: collision with root package name */
    public int f3210n;

    /* renamed from: o, reason: collision with root package name */
    public int f3211o;

    /* renamed from: p, reason: collision with root package name */
    public final b1.t f3212p;

    /* renamed from: q, reason: collision with root package name */
    public final b1.t f3213q;

    /* renamed from: r, reason: collision with root package name */
    public final b1.t f3214r;

    /* renamed from: s, reason: collision with root package name */
    public i.v f3215s;

    /* renamed from: t, reason: collision with root package name */
    public int f3216t;

    /* renamed from: u, reason: collision with root package name */
    public int f3217u;

    /* renamed from: v, reason: collision with root package name */
    public int f3218v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3219w;

    /* renamed from: x, reason: collision with root package name */
    public i.u f3220x;

    public f2(c2 c2Var) {
        this.f3197a = c2Var;
        int[] iArr = c2Var.f3159d;
        this.f3198b = iArr;
        Object[] objArr = c2Var.f3161f;
        this.f3199c = objArr;
        this.f3200d = c2Var.f3167l;
        this.f3201e = c2Var.f3168m;
        this.f3202f = c2Var.f3169n;
        int i4 = c2Var.f3160e;
        this.f3203g = i4;
        this.f3204h = (iArr.length / 5) - i4;
        int i5 = c2Var.f3162g;
        this.f3207k = i5;
        this.f3208l = objArr.length - i5;
        this.f3209m = i4;
        this.f3212p = new b1.t();
        this.f3213q = new b1.t();
        this.f3214r = new b1.t();
        this.f3217u = i4;
        this.f3218v = -1;
    }

    public static int i(int i4, int i5, int i6, int i7) {
        return i4 > i5 ? -(((i7 - i6) - i4) + 1) : i4;
    }

    public static void y(f2 f2Var) {
        int i4 = f2Var.f3218v;
        int iR = f2Var.r(i4);
        int[] iArr = f2Var.f3198b;
        int i5 = (iR * 5) + 1;
        int i6 = iArr[i5];
        if ((i6 & 134217728) != 0) {
            return;
        }
        int i7 = (i6 & (-134217729)) | 134217728;
        iArr[i5] = i7;
        if ((67108864 & i7) != 0) {
            return;
        }
        f2Var.S(f2Var.D(iArr, i4));
    }

    public final void A(int i4) {
        a aVar;
        int i5;
        a aVar2;
        int i6;
        int i7;
        int i8 = this.f3204h;
        int i9 = this.f3203g;
        if (i9 != i4) {
            if (!this.f3200d.isEmpty()) {
                int iO = o() - this.f3204h;
                if (i9 < i4) {
                    for (int iB = e2.b(this.f3200d, i9, iO); iB < this.f3200d.size() && (i6 = (aVar2 = (a) this.f3200d.get(iB)).f3132a) < 0 && (i7 = i6 + iO) < i4; iB++) {
                        aVar2.f3132a = i7;
                    }
                } else {
                    for (int iB2 = e2.b(this.f3200d, i4, iO); iB2 < this.f3200d.size() && (i5 = (aVar = (a) this.f3200d.get(iB2)).f3132a) >= 0; iB2++) {
                        aVar.f3132a = -(iO - i5);
                    }
                }
            }
            if (i8 > 0) {
                int[] iArr = this.f3198b;
                int i10 = i4 * 5;
                int i11 = i8 * 5;
                int i12 = i9 * 5;
                if (i4 < i9) {
                    e3.l.N(iArr, iArr, i11 + i10, i10, i12);
                } else {
                    e3.l.N(iArr, iArr, i12, i12 + i11, i10 + i11);
                }
            }
            if (i4 < i9) {
                i9 = i4 + i8;
            }
            int iO2 = o();
            if (i9 >= iO2) {
                s.c("Check failed");
            }
            while (i9 < iO2) {
                int i13 = (i9 * 5) + 2;
                int i14 = this.f3198b[i13];
                int iP = i14 > -2 ? i14 : (p() + i14) - (-2);
                if (iP >= i4) {
                    iP = -((p() - iP) - (-2));
                }
                if (iP != i14) {
                    this.f3198b[i13] = iP;
                }
                i9++;
                if (i9 == i4) {
                    i9 += i8;
                }
            }
        }
        this.f3203g = i4;
    }

    public final void B(int i4, int i5) {
        int i6 = this.f3208l;
        int i7 = this.f3207k;
        int i8 = this.f3209m;
        if (i7 != i4) {
            Object[] objArr = this.f3199c;
            if (i4 < i7) {
                System.arraycopy(objArr, i4, objArr, i4 + i6, i7 - i4);
            } else {
                int i9 = i7 + i6;
                System.arraycopy(objArr, i9, objArr, i7, (i4 + i6) - i9);
            }
        }
        int iMin = Math.min(i5 + 1, p());
        if (i8 != iMin) {
            int length = this.f3199c.length - i6;
            if (iMin < i8) {
                int iR = r(iMin);
                int iR2 = r(i8);
                int i10 = this.f3203g;
                while (iR < iR2) {
                    int i11 = (iR * 5) + 4;
                    int i12 = this.f3198b[i11];
                    if (!(i12 >= 0)) {
                        s.c("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f3198b[i11] = -((length - i12) + 1);
                    iR++;
                    if (iR == i10) {
                        iR += this.f3204h;
                    }
                }
            } else {
                int iR3 = r(i8);
                int iR4 = r(iMin);
                while (iR3 < iR4) {
                    int i13 = (iR3 * 5) + 4;
                    int i14 = this.f3198b[i13];
                    if (!(i14 < 0)) {
                        s.c("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f3198b[i13] = i14 + length + 1;
                    iR3++;
                    if (iR3 == this.f3203g) {
                        iR3 += this.f3204h;
                    }
                }
            }
            this.f3209m = iMin;
        }
        this.f3207k = i4;
    }

    public final Object C(int i4) {
        int iR = r(i4);
        int[] iArr = this.f3198b;
        if ((iArr[(iR * 5) + 1] & 1073741824) != 0) {
            return this.f3199c[h(g(iArr, iR))];
        }
        return null;
    }

    public final int D(int[] iArr, int i4) {
        int i5 = iArr[(r(i4) * 5) + 2];
        return i5 > -2 ? i5 : (p() + i5) - (-2);
    }

    public final Object E(Object obj) {
        if (this.f3210n > 0) {
            w(1, this.f3218v);
        }
        Object[] objArr = this.f3199c;
        int i4 = this.f3205i;
        this.f3205i = i4 + 1;
        Object obj2 = objArr[h(i4)];
        if (this.f3205i > this.f3206j) {
            s.c("Writing to an invalid slot");
        }
        this.f3199c[h(this.f3205i - 1)] = obj;
        return obj2;
    }

    public final void F() {
        int i4;
        i.u uVar = this.f3220x;
        if (uVar != null) {
            while (uVar.f1588b != 0) {
                int iO = y.o(uVar);
                int iR = r(iO);
                int iT = iO + 1;
                int iT2 = t(iO) + iO;
                while (true) {
                    if (iT >= iT2) {
                        i4 = 0;
                        break;
                    } else {
                        if ((this.f3198b[(r(iT) * 5) + 1] & 201326592) != 0) {
                            i4 = 1;
                            break;
                        }
                        iT += t(iT);
                    }
                }
                int[] iArr = this.f3198b;
                int i5 = (iR * 5) + 1;
                int i6 = iArr[i5];
                if (((67108864 & i6) != 0 ? 1 : 0) != i4) {
                    iArr[i5] = (i4 << 26) | ((-67108865) & i6);
                    int iD = D(iArr, iO);
                    if (iD >= 0) {
                        y.e(uVar, iD);
                    }
                }
            }
        }
    }

    public final boolean G() {
        if (!(this.f3210n == 0)) {
            s.c("Cannot remove group while inserting");
        }
        int i4 = this.f3216t;
        int i5 = this.f3205i;
        int iG = g(this.f3198b, r(i4));
        int iK = K();
        N(this.f3218v);
        i.u uVar = this.f3220x;
        if (uVar != null) {
            while (true) {
                int i6 = uVar.f1588b;
                if (i6 == 0) {
                    break;
                }
                if (i6 == 0) {
                    j.a.e("IntList is empty.");
                    throw null;
                }
                if (uVar.f1587a[0] < i4) {
                    break;
                }
                y.o(uVar);
            }
        }
        boolean zH = H(i4, this.f3216t - i4);
        I(iG, this.f3205i - iG, i4 - 1);
        this.f3216t = i4;
        this.f3205i = i5;
        this.f3211o -= iK;
        return zH;
    }

    public final boolean H(int i4, int i5) {
        if (i5 > 0) {
            ArrayList arrayList = this.f3200d;
            A(i4);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f3201e;
                int i6 = i4 + i5;
                int iB = e2.b(this.f3200d, i6, o() - this.f3204h);
                if (iB >= this.f3200d.size()) {
                    iB--;
                }
                int i7 = iB + 1;
                int i8 = 0;
                while (iB >= 0) {
                    a aVar = (a) this.f3200d.get(iB);
                    int iC = c(aVar);
                    if (iC < i4) {
                        break;
                    }
                    if (iC < i6) {
                        aVar.f3132a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i8 == 0) {
                            i8 = iB + 1;
                        }
                        i7 = iB;
                    }
                    iB--;
                }
                z = i7 < i8;
                if (z) {
                    this.f3200d.subList(i7, i8).clear();
                }
            }
            this.f3203g = i4;
            this.f3204h += i5;
            int i9 = this.f3209m;
            if (i9 > i4) {
                this.f3209m = Math.max(i4, i9 - i5);
            }
            int i10 = this.f3217u;
            if (i10 >= this.f3203g) {
                this.f3217u = i10 - i5;
            }
            int i11 = this.f3218v;
            if (i11 >= 0 && (this.f3198b[(r(i11) * 5) + 1] & 67108864) != 0) {
                S(i11);
            }
        }
        return z;
    }

    public final void I(int i4, int i5, int i6) {
        if (i5 > 0) {
            int i7 = this.f3208l;
            int i8 = i4 + i5;
            B(i8, i6);
            this.f3207k = i4;
            this.f3208l = i7 + i5;
            e3.l.T(this.f3199c, i4, i8);
            int i9 = this.f3206j;
            if (i9 >= i4) {
                this.f3206j = i9 - i5;
            }
        }
    }

    public final Object J(int i4, int i5, Object obj) {
        int iM = M(this.f3198b, r(i4));
        int iG = g(this.f3198b, r(i4 + 1));
        int i6 = iM + i5;
        if (i6 < iM || i6 >= iG) {
            s.c("Write to an invalid slot index " + i5 + " for group " + i4);
        }
        int iH = h(i6);
        Object[] objArr = this.f3199c;
        Object obj2 = objArr[iH];
        objArr[iH] = obj;
        return obj2;
    }

    public final int K() {
        int iR = r(this.f3216t);
        int iA = e2.a(this.f3198b, iR) + this.f3216t;
        this.f3216t = iA;
        this.f3205i = g(this.f3198b, r(iA));
        int i4 = this.f3198b[(iR * 5) + 1];
        if ((1073741824 & i4) != 0) {
            return 1;
        }
        return i4 & 67108863;
    }

    public final void L() {
        int i4 = this.f3217u;
        this.f3216t = i4;
        this.f3205i = g(this.f3198b, r(i4));
    }

    public final int M(int[] iArr, int i4) {
        if (i4 >= o()) {
            return this.f3199c.length - this.f3208l;
        }
        int iC = e2.c(iArr, i4);
        return iC < 0 ? (this.f3199c.length - this.f3208l) + iC + 1 : iC;
    }

    public final m0 N(int i4) {
        a aVarQ;
        HashMap map = this.f3201e;
        if (map == null || (aVarQ = Q(i4)) == null) {
            return null;
        }
        return (m0) map.get(aVarQ);
    }

    public final void O() {
        if (this.f3210n != 0) {
            s.c("Key must be supplied when inserting");
        }
        u0 u0Var = k.f3242a;
        P(0, u0Var, false, u0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(int i4, Object obj, boolean z4, Object obj2) {
        int i5;
        int i6 = this.f3218v;
        Object[] objArr = this.f3210n > 0;
        this.f3214r.c(this.f3211o);
        u0 u0Var = k.f3242a;
        if (objArr == true) {
            int i7 = this.f3216t;
            int iG = g(this.f3198b, r(i7));
            v(1);
            this.f3205i = iG;
            this.f3206j = iG;
            int iR = r(i7);
            int i8 = obj != u0Var ? 1 : 0;
            int i9 = (z4 || obj2 == u0Var) ? 0 : 1;
            int i10 = i(iG, this.f3207k, this.f3208l, this.f3199c.length);
            if (i10 >= 0 && this.f3209m < i7) {
                i10 = -(((this.f3199c.length - this.f3208l) - i10) + 1);
            }
            int[] iArr = this.f3198b;
            int i11 = this.f3218v;
            int i12 = iR * 5;
            iArr[i12] = i4;
            iArr[i12 + 1] = ((z4 ? 1 : 0) << 30) | (i8 << 29) | (i9 << 28);
            iArr[i12 + 2] = i11;
            iArr[i12 + 3] = 0;
            iArr[i12 + 4] = i10;
            int i13 = (z4 ? 1 : 0) + i8 + i9;
            if (i13 > 0) {
                w(i13, i7);
                Object[] objArr2 = this.f3199c;
                int i14 = this.f3205i;
                if (z4) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                if (i8 != 0) {
                    objArr2[i14] = obj;
                    i14++;
                }
                if (i9 != 0) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                this.f3205i = i14;
            }
            this.f3211o = 0;
            i5 = i7 + 1;
            this.f3218v = i7;
            this.f3216t = i5;
            if (i6 >= 0) {
                N(i6);
            }
        } else {
            this.f3212p.c(i6);
            this.f3213q.c((o() - this.f3204h) - this.f3217u);
            int i15 = this.f3216t;
            int iR2 = r(i15);
            if (!p3.g.a(obj2, u0Var)) {
                if (z4) {
                    T(this.f3216t, obj2);
                } else {
                    R(obj2);
                }
            }
            this.f3205i = M(this.f3198b, iR2);
            this.f3206j = g(this.f3198b, r(this.f3216t + 1));
            int[] iArr2 = this.f3198b;
            int i16 = iR2 * 5;
            this.f3211o = iArr2[i16 + 1] & 67108863;
            this.f3218v = i15;
            this.f3216t = i15 + 1;
            i5 = i15 + iArr2[i16 + 3];
        }
        this.f3217u = i5;
    }

    public final a Q(int i4) {
        ArrayList arrayList;
        int iE;
        if (i4 < 0 || i4 >= p() || (iE = e2.e((arrayList = this.f3200d), i4, p())) < 0) {
            return null;
        }
        return (a) arrayList.get(iE);
    }

    public final void R(Object obj) {
        int iR = r(this.f3216t);
        int i4 = (iR * 5) + 1;
        if ((this.f3198b[i4] & 268435456) == 0) {
            s.c("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.f3199c;
        int[] iArr = this.f3198b;
        objArr[h(Integer.bitCount(iArr[i4] >> 29) + g(iArr, iR))] = obj;
    }

    public final void S(int i4) {
        if (i4 >= 0) {
            i.u uVar = this.f3220x;
            if (uVar == null) {
                uVar = new i.u();
                this.f3220x = uVar;
            }
            y.e(uVar, i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r4.r(r5)
            int[] r1 = r4.f3198b
            int r2 = r1.length
            if (r0 >= r2) goto L15
            int r2 = r0 * 5
            r3 = 1
            int r2 = r2 + r3
            r1 = r1[r2]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto L15
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L2e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Updating the node of a group at "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " that was not created with as a node group"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            v.s.c(r5)
        L2e:
            java.lang.Object[] r5 = r4.f3199c
            int[] r1 = r4.f3198b
            int r0 = r4.g(r1, r0)
            int r0 = r4.h(r0)
            r5[r0] = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.f2.T(int, java.lang.Object):void");
    }

    public final void a(int i4) {
        boolean z4 = false;
        if (!(i4 >= 0)) {
            s.c("Cannot seek backwards");
        }
        if (!(this.f3210n <= 0)) {
            n1.b("Cannot call seek() while inserting");
        }
        if (i4 == 0) {
            return;
        }
        int i5 = this.f3216t + i4;
        if (i5 >= this.f3218v && i5 <= this.f3217u) {
            z4 = true;
        }
        if (!z4) {
            s.c("Cannot seek outside the current group (" + this.f3218v + '-' + this.f3217u + ')');
        }
        this.f3216t = i5;
        int iG = g(this.f3198b, r(i5));
        this.f3205i = iG;
        this.f3206j = iG;
    }

    public final a b(int i4) {
        ArrayList arrayList = this.f3200d;
        int iE = e2.e(arrayList, i4, p());
        if (iE >= 0) {
            return (a) arrayList.get(iE);
        }
        if (i4 > this.f3203g) {
            i4 = -(p() - i4);
        }
        a aVar = new a(i4);
        arrayList.add(-(iE + 1), aVar);
        return aVar;
    }

    public final int c(a aVar) {
        int i4 = aVar.f3132a;
        return i4 < 0 ? p() + i4 : i4;
    }

    public final void d() {
        int i4 = this.f3210n;
        this.f3210n = i4 + 1;
        if (i4 == 0) {
            this.f3213q.c((o() - this.f3204h) - this.f3217u);
        }
    }

    public final void e(boolean z4) {
        this.f3219w = true;
        if (z4 && this.f3212p.f514b == 0) {
            A(p());
            B(this.f3199c.length - this.f3208l, this.f3203g);
            int i4 = this.f3207k;
            e3.l.T(this.f3199c, i4, this.f3208l + i4);
            F();
        }
        int[] iArr = this.f3198b;
        int i5 = this.f3203g;
        Object[] objArr = this.f3199c;
        int i6 = this.f3207k;
        ArrayList arrayList = this.f3200d;
        HashMap map = this.f3201e;
        i.v vVar = this.f3202f;
        c2 c2Var = this.f3197a;
        if (!c2Var.f3165j) {
            n1.a("Unexpected writer close()");
        }
        c2Var.f3165j = false;
        c2Var.f3159d = iArr;
        c2Var.f3160e = i5;
        c2Var.f3161f = objArr;
        c2Var.f3162g = i6;
        c2Var.f3167l = arrayList;
        c2Var.f3168m = map;
        c2Var.f3169n = vVar;
    }

    public final int f(int i4) {
        return g(this.f3198b, r(i4));
    }

    public final int g(int[] iArr, int i4) {
        if (i4 >= o()) {
            return this.f3199c.length - this.f3208l;
        }
        int i5 = iArr[(i4 * 5) + 4];
        return i5 < 0 ? (this.f3199c.length - this.f3208l) + i5 + 1 : i5;
    }

    public final int h(int i4) {
        return (this.f3208l * (i4 < this.f3207k ? 0 : 1)) + i4;
    }

    public final void j() {
        i.b0 b0Var;
        boolean z4 = this.f3210n > 0;
        int i4 = this.f3216t;
        int i5 = this.f3217u;
        int i6 = this.f3218v;
        int iR = r(i6);
        int i7 = this.f3211o;
        int i8 = i4 - i6;
        int i9 = iR * 5;
        int i10 = i9 + 1;
        boolean z5 = (this.f3198b[i10] & 1073741824) != 0;
        b1.t tVar = this.f3214r;
        if (z4) {
            i.v vVar = this.f3215s;
            if (vVar != null && (b0Var = (i.b0) vVar.b(i6)) != null) {
                Object[] objArr = b0Var.f1470a;
                int i11 = b0Var.f1471b;
                for (int i12 = 0; i12 < i11; i12++) {
                    E(objArr[i12]);
                }
            }
            int[] iArr = this.f3198b;
            iArr[i9 + 3] = i8;
            e2.d(iArr, iR, i7);
            int iB = tVar.b();
            if (z5) {
                i7 = 1;
            }
            this.f3211o = iB + i7;
            int iD = D(this.f3198b, i6);
            this.f3218v = iD;
            int iP = iD < 0 ? p() : r(iD + 1);
            int iG = iP >= 0 ? g(this.f3198b, iP) : 0;
            this.f3205i = iG;
            this.f3206j = iG;
            return;
        }
        if (i4 != i5) {
            s.c("Expected to be at the end of a group");
        }
        int[] iArr2 = this.f3198b;
        int i13 = i9 + 3;
        int i14 = iArr2[i13];
        int i15 = iArr2[i10] & 67108863;
        iArr2[i13] = i8;
        e2.d(iArr2, iR, i7);
        int iB2 = this.f3212p.b();
        this.f3217u = (o() - this.f3204h) - this.f3213q.b();
        this.f3218v = iB2;
        int iD2 = D(this.f3198b, i6);
        int iB3 = tVar.b();
        this.f3211o = iB3;
        if (iD2 == iB2) {
            this.f3211o = iB3 + (z5 ? 0 : i7 - i15);
            return;
        }
        int i16 = i8 - i14;
        int i17 = z5 ? 0 : i7 - i15;
        if (i16 != 0 || i17 != 0) {
            while (iD2 != 0 && iD2 != iB2 && (i17 != 0 || i16 != 0)) {
                int iR2 = r(iD2);
                if (i16 != 0) {
                    int[] iArr3 = this.f3198b;
                    int i18 = (iR2 * 5) + 3;
                    iArr3[i18] = iArr3[i18] + i16;
                }
                if (i17 != 0) {
                    int[] iArr4 = this.f3198b;
                    e2.d(iArr4, iR2, (iArr4[(iR2 * 5) + 1] & 67108863) + i17);
                }
                int[] iArr5 = this.f3198b;
                if ((iArr5[(iR2 * 5) + 1] & 1073741824) != 0) {
                    i17 = 0;
                }
                iD2 = D(iArr5, iD2);
            }
        }
        this.f3211o += i17;
    }

    public final void k() {
        if (this.f3210n <= 0) {
            n1.b("Unbalanced begin/end insert");
        }
        int i4 = this.f3210n - 1;
        this.f3210n = i4;
        if (i4 == 0) {
            if (this.f3214r.f514b != this.f3212p.f514b) {
                s.c("startGroup/endGroup mismatch while inserting");
            }
            this.f3217u = (o() - this.f3204h) - this.f3213q.b();
        }
    }

    public final void l(int i4) {
        boolean z4 = false;
        if (!(this.f3210n <= 0)) {
            s.c("Cannot call ensureStarted() while inserting");
        }
        int i5 = this.f3218v;
        if (i5 != i4) {
            if (i4 >= i5 && i4 < this.f3217u) {
                z4 = true;
            }
            if (!z4) {
                s.c("Started group at " + i4 + " must be a subgroup of the group at " + i5);
            }
            int i6 = this.f3216t;
            int i7 = this.f3205i;
            int i8 = this.f3206j;
            this.f3216t = i4;
            O();
            this.f3216t = i6;
            this.f3205i = i7;
            this.f3206j = i8;
        }
    }

    public final void m(int i4, int i5, int i6) {
        if (i4 >= this.f3203g) {
            i4 = -((p() - i4) + 2);
        }
        while (i6 < i5) {
            this.f3198b[(r(i6) * 5) + 2] = i4;
            int i7 = this.f3198b[(r(i6) * 5) + 3] + i6;
            m(i6, i7, i6 + 1);
            i6 = i7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00eb, code lost:
    
        j.a.d("Index must be between 0 and size");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f0, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(int r20, o3.e r21) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.f2.n(int, o3.e):void");
    }

    public final int o() {
        return this.f3198b.length / 5;
    }

    public final int p() {
        return o() - this.f3204h;
    }

    public final Object q(int i4) {
        int iR = r(i4);
        int[] iArr = this.f3198b;
        int i5 = (iR * 5) + 1;
        if ((iArr[i5] & 268435456) == 0) {
            return k.f3242a;
        }
        return this.f3199c[Integer.bitCount(iArr[i5] >> 29) + g(iArr, iR)];
    }

    public final int r(int i4) {
        return (this.f3204h * (i4 < this.f3203g ? 0 : 1)) + i4;
    }

    public final Object s(int i4) {
        int iR = r(i4);
        int[] iArr = this.f3198b;
        int i5 = iR * 5;
        int i6 = iArr[i5 + 1];
        if ((536870912 & i6) == 0) {
            return null;
        }
        return this.f3199c[Integer.bitCount(i6 >> 30) + iArr[i5 + 4]];
    }

    public final int t(int i4) {
        return e2.a(this.f3198b, r(i4));
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f3216t + " end=" + this.f3217u + " size = " + p() + " gap=" + this.f3203g + '-' + (this.f3203g + this.f3204h) + ')';
    }

    public final boolean u(int i4, int i5) {
        int iO;
        int iT;
        if (i5 == this.f3218v) {
            iO = this.f3217u;
        } else {
            b1.t tVar = this.f3212p;
            if (i5 > tVar.a(0)) {
                iT = t(i5);
            } else {
                int[] iArr = tVar.f513a;
                int iMin = Math.min(iArr.length, tVar.f514b);
                int i6 = 0;
                while (true) {
                    if (i6 >= iMin) {
                        i6 = -1;
                        break;
                    }
                    if (iArr[i6] == i5) {
                        break;
                    }
                    i6++;
                }
                if (i6 < 0) {
                    iT = t(i5);
                } else {
                    iO = (o() - this.f3204h) - this.f3213q.f513a[i6];
                }
            }
            iO = iT + i5;
        }
        return i4 > i5 && i4 < iO;
    }

    public final void v(int i4) {
        if (i4 > 0) {
            int i5 = this.f3216t;
            A(i5);
            int i6 = this.f3203g;
            int i7 = this.f3204h;
            int[] iArr = this.f3198b;
            int length = iArr.length / 5;
            int i8 = length - i7;
            if (i7 < i4) {
                int iMax = Math.max(Math.max(length * 2, i8 + i4), 32);
                int[] iArr2 = new int[iMax * 5];
                int i9 = iMax - i8;
                e3.l.N(iArr, iArr2, 0, 0, i6 * 5);
                e3.l.N(iArr, iArr2, (i6 + i9) * 5, (i7 + i6) * 5, length * 5);
                this.f3198b = iArr2;
                i7 = i9;
            }
            int i10 = this.f3217u;
            if (i10 >= i6) {
                this.f3217u = i10 + i4;
            }
            int i11 = i6 + i4;
            this.f3203g = i11;
            this.f3204h = i7 - i4;
            int i12 = i(i8 > 0 ? f(i5 + i4) : 0, this.f3209m >= i6 ? this.f3207k : 0, this.f3208l, this.f3199c.length);
            for (int i13 = i6; i13 < i11; i13++) {
                this.f3198b[(i13 * 5) + 4] = i12;
            }
            int i14 = this.f3209m;
            if (i14 >= i6) {
                this.f3209m = i14 + i4;
            }
        }
    }

    public final void w(int i4, int i5) {
        if (i4 > 0) {
            B(this.f3205i, i5);
            int i6 = this.f3207k;
            int i7 = this.f3208l;
            if (i7 < i4) {
                Object[] objArr = this.f3199c;
                int length = objArr.length;
                int i8 = length - i7;
                int iMax = Math.max(Math.max(length * 2, i8 + i4), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i9 = 0; i9 < iMax; i9++) {
                    objArr2[i9] = null;
                }
                int i10 = iMax - i8;
                int i11 = i7 + i6;
                System.arraycopy(objArr, 0, objArr2, 0, i6);
                System.arraycopy(objArr, i11, objArr2, i6 + i10, length - i11);
                this.f3199c = objArr2;
                i7 = i10;
            }
            int i12 = this.f3206j;
            if (i12 >= i6) {
                this.f3206j = i12 + i4;
            }
            this.f3207k = i6 + i4;
            this.f3208l = i7 - i4;
        }
    }

    public final boolean x(int i4) {
        return (this.f3198b[(r(i4) * 5) + 1] & 1073741824) != 0;
    }

    public final void z(c2 c2Var, int i4) {
        if (this.f3210n <= 0) {
            s.c("Check failed");
        }
        if (i4 == 0 && this.f3216t == 0 && this.f3197a.f3160e == 0) {
            int[] iArr = c2Var.f3159d;
            int i5 = iArr[(i4 * 5) + 3];
            int i6 = c2Var.f3160e;
            if (i5 == i6) {
                int[] iArr2 = this.f3198b;
                Object[] objArr = this.f3199c;
                ArrayList arrayList = this.f3200d;
                HashMap map = this.f3201e;
                i.v vVar = this.f3202f;
                Object[] objArr2 = c2Var.f3161f;
                int i7 = c2Var.f3162g;
                HashMap map2 = c2Var.f3168m;
                i.v vVar2 = c2Var.f3169n;
                this.f3198b = iArr;
                this.f3199c = objArr2;
                this.f3200d = c2Var.f3167l;
                this.f3203g = i6;
                this.f3204h = (iArr.length / 5) - i6;
                this.f3207k = i7;
                this.f3208l = objArr2.length - i7;
                this.f3209m = i6;
                this.f3201e = map2;
                this.f3202f = vVar2;
                c2Var.f3159d = iArr2;
                c2Var.f3160e = 0;
                c2Var.f3161f = objArr;
                c2Var.f3162g = 0;
                c2Var.f3167l = arrayList;
                c2Var.f3168m = map;
                c2Var.f3169n = vVar;
                return;
            }
        }
        f2 f2VarD = c2Var.d();
        try {
            y.j(f2VarD, i4, this, true, true, false);
            f2VarD.e(true);
        } catch (Throwable th) {
            f2VarD.e(false);
            throw th;
        }
    }
}
