package v;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import v.l;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class x3 {

    /* renamed from: y, reason: collision with root package name */
    public static final a f5545y = new a(null);

    /* renamed from: z, reason: collision with root package name */
    public static final int f5546z = 8;

    /* renamed from: a, reason: collision with root package name */
    private final u3 f5547a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f5548b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f5549c;

    /* renamed from: d, reason: collision with root package name */
    private ArrayList f5550d;

    /* renamed from: e, reason: collision with root package name */
    private HashMap f5551e;

    /* renamed from: f, reason: collision with root package name */
    private i.d0 f5552f;

    /* renamed from: g, reason: collision with root package name */
    private int f5553g;

    /* renamed from: h, reason: collision with root package name */
    private int f5554h;

    /* renamed from: i, reason: collision with root package name */
    private int f5555i;

    /* renamed from: j, reason: collision with root package name */
    private int f5556j;

    /* renamed from: k, reason: collision with root package name */
    private int f5557k;

    /* renamed from: l, reason: collision with root package name */
    private int f5558l;

    /* renamed from: m, reason: collision with root package name */
    private int f5559m;

    /* renamed from: n, reason: collision with root package name */
    private int f5560n;

    /* renamed from: o, reason: collision with root package name */
    private int f5561o;

    /* renamed from: s, reason: collision with root package name */
    private i.d0 f5565s;

    /* renamed from: t, reason: collision with root package name */
    private int f5566t;

    /* renamed from: u, reason: collision with root package name */
    private int f5567u;

    /* renamed from: w, reason: collision with root package name */
    private boolean f5569w;

    /* renamed from: x, reason: collision with root package name */
    private i.c0 f5570x;

    /* renamed from: p, reason: collision with root package name */
    private final e1 f5562p = new e1();

    /* renamed from: q, reason: collision with root package name */
    private final e1 f5563q = new e1();

    /* renamed from: r, reason: collision with root package name */
    private final e1 f5564r = new e1();

    /* renamed from: v, reason: collision with root package name */
    private int f5568v = -1;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List b(x3 x3Var, int i5, x3 x3Var2, boolean z4, boolean z5, boolean z6) {
            boolean zK0;
            List listK;
            int iH0 = x3Var.h0(i5);
            int i6 = i5 + iH0;
            int iN = x3Var.N(i5);
            int iN2 = x3Var.N(i6);
            int i7 = iN2 - iN;
            boolean zK = x3Var.K(i5);
            x3Var2.m0(iH0);
            x3Var2.n0(i7, x3Var2.Z());
            if (x3Var.f5553g < i6) {
                x3Var.v0(i6);
            }
            if (x3Var.f5557k < iN2) {
                x3Var.x0(iN2, i6);
            }
            int[] iArr = x3Var2.f5548b;
            int iZ = x3Var2.Z();
            int i8 = iZ * 5;
            j3.k.e(x3Var.f5548b, iArr, i8, i5 * 5, i6 * 5);
            Object[] objArr = x3Var2.f5549c;
            int i9 = x3Var2.f5555i;
            System.arraycopy(x3Var.f5549c, iN, objArr, i9, i7);
            int iA0 = x3Var2.a0();
            iArr[i8 + 2] = iA0;
            int i10 = iZ - i5;
            int i11 = iZ + iH0;
            int iO = i9 - x3Var2.O(iArr, iZ);
            int i12 = x3Var2.f5559m;
            int i13 = x3Var2.f5558l;
            int length = objArr.length;
            int i14 = i12;
            int i15 = iZ;
            while (true) {
                zK0 = false;
                if (i15 >= i11) {
                    break;
                }
                if (i15 != iZ) {
                    int i16 = (i15 * 5) + 2;
                    iArr[i16] = iArr[i16] + i10;
                }
                int[] iArr2 = iArr;
                int i17 = iZ;
                iArr2[(i15 * 5) + 4] = x3Var2.Q(x3Var2.O(iArr, i15) + iO, i14 >= i15 ? x3Var2.f5557k : 0, i13, length);
                if (i15 == i14) {
                    i14++;
                }
                i15++;
                iZ = i17;
                iArr = iArr2;
            }
            int[] iArr3 = iArr;
            x3Var2.f5559m = i14;
            int iQ = w3.q(x3Var.f5550d, i5, x3Var.b0());
            int iQ2 = w3.q(x3Var.f5550d, i6, x3Var.b0());
            if (iQ < iQ2) {
                ArrayList arrayList = x3Var.f5550d;
                ArrayList arrayList2 = new ArrayList(iQ2 - iQ);
                for (int i18 = iQ; i18 < iQ2; i18++) {
                    b bVar = (b) arrayList.get(i18);
                    bVar.c(bVar.a() + i10);
                    arrayList2.add(bVar);
                }
                x3Var2.f5550d.addAll(w3.q(x3Var2.f5550d, x3Var2.Z(), x3Var2.b0()), arrayList2);
                arrayList.subList(iQ, iQ2).clear();
                listK = arrayList2;
            } else {
                listK = j3.q.k();
            }
            if (!listK.isEmpty()) {
                HashMap map = x3Var.f5551e;
                HashMap map2 = x3Var2.f5551e;
                if (map != null && map2 != null) {
                    int size = listK.size();
                    for (int i19 = 0; i19 < size; i19++) {
                    }
                }
            }
            x3Var2.a0();
            x3Var2.b1(iA0);
            int iC0 = x3Var.C0(i5);
            if (z6) {
                if (z4) {
                    boolean z7 = iC0 >= 0;
                    if (z7) {
                        x3Var.d1();
                        x3Var.A(iC0 - x3Var.Z());
                        x3Var.d1();
                    }
                    x3Var.A(i5 - x3Var.Z());
                    boolean zJ0 = x3Var.J0();
                    if (z7) {
                        x3Var.U0();
                        x3Var.R();
                        x3Var.U0();
                        x3Var.R();
                    }
                    zK0 = zJ0;
                } else {
                    zK0 = x3Var.K0(i5, iH0);
                    x3Var.L0(iN, i7, i5 - 1);
                }
            }
            if (zK0) {
                v.t("Unexpectedly removed anchors");
            }
            int i20 = x3Var2.f5561o;
            int i21 = iArr3[i8 + 1];
            x3Var2.f5561o = i20 + ((1073741824 & i21) == 0 ? i21 & 67108863 : 1);
            if (z5) {
                x3Var2.f5566t = i11;
                x3Var2.f5555i = i9 + i7;
            }
            if (zK) {
                x3Var2.m1(iA0);
            }
            return listK;
        }

        static /* synthetic */ List c(a aVar, x3 x3Var, int i5, x3 x3Var2, boolean z4, boolean z5, boolean z6, int i6, Object obj) {
            if ((i6 & 32) != 0) {
                z6 = true;
            }
            return aVar.b(x3Var, i5, x3Var2, z4, z5, z6);
        }

        private a() {
        }
    }

    public x3(u3 u3Var) {
        this.f5547a = u3Var;
        this.f5548b = u3Var.n();
        this.f5549c = u3Var.p();
        this.f5550d = u3Var.l();
        this.f5551e = u3Var.r();
        this.f5552f = u3Var.m();
        this.f5553g = u3Var.o();
        this.f5554h = (this.f5548b.length / 5) - u3Var.o();
        this.f5557k = u3Var.q();
        this.f5558l = this.f5549c.length - u3Var.q();
        this.f5559m = u3Var.o();
        this.f5567u = u3Var.o();
    }

    private final int B0(int[] iArr, int i5) {
        return O(iArr, i5);
    }

    private final int D0(int[] iArr, int i5) {
        return E0(iArr[(e0(i5) * 5) + 2]);
    }

    private final int E(int[] iArr, int i5) {
        return O(iArr, i5) + Integer.bitCount(iArr[(i5 * 5) + 1] >> 29);
    }

    private final int E0(int i5) {
        return i5 > -2 ? i5 : (b0() + i5) - (-2);
    }

    private final int F0(int i5, int i6) {
        return i5 < i6 ? i5 : -((b0() - i5) + 2);
    }

    private final boolean G(int i5) {
        int iH0 = i5 + 1;
        int iH02 = i5 + h0(i5);
        while (iH0 < iH02) {
            if ((this.f5548b[(e0(iH0) * 5) + 1] & 201326592) != 0) {
                return true;
            }
            iH0 += h0(iH0);
        }
        return false;
    }

    private final Object G0(Object obj) {
        Object objS0 = S0();
        R0(obj);
        return objS0;
    }

    private final void H0() {
        i.c0 c0Var = this.f5570x;
        if (c0Var != null) {
            while (r2.d(c0Var)) {
                n1(r2.f(c0Var), c0Var);
            }
        }
    }

    private final void I() {
        int i5 = this.f5557k;
        j3.k.o(this.f5549c, null, i5, this.f5558l + i5);
    }

    private final boolean I0(int i5, int i6, HashMap map) {
        int i7 = i6 + i5;
        int iQ = w3.q(this.f5550d, i7, X() - this.f5554h);
        if (iQ >= this.f5550d.size()) {
            iQ--;
        }
        int i8 = iQ + 1;
        int i9 = 0;
        while (iQ >= 0) {
            b bVar = (b) this.f5550d.get(iQ);
            int iC = C(bVar);
            if (iC < i5) {
                break;
            }
            if (iC < i7) {
                bVar.c(Integer.MIN_VALUE);
                if (map != null) {
                }
                if (i9 == 0) {
                    i9 = iQ + 1;
                }
                i8 = iQ;
            }
            iQ--;
        }
        boolean z4 = i8 < i9;
        if (z4) {
            this.f5550d.subList(i8, i9).clear();
        }
        return z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K(int i5) {
        return i5 >= 0 && (this.f5548b[(e0(i5) * 5) + 1] & 201326592) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K0(int i5, int i6) {
        if (i6 > 0) {
            ArrayList arrayList = this.f5550d;
            v0(i5);
            zI0 = arrayList.isEmpty() ? false : I0(i5, i6, this.f5551e);
            this.f5553g = i5;
            this.f5554h += i6;
            int i7 = this.f5559m;
            if (i7 > i5) {
                this.f5559m = Math.max(i5, i7 - i6);
            }
            int i8 = this.f5567u;
            if (i8 >= this.f5553g) {
                this.f5567u = i8 - i6;
            }
            int i9 = this.f5568v;
            if (L(i9)) {
                m1(i9);
            }
        }
        return zI0;
    }

    private final boolean L(int i5) {
        return i5 >= 0 && (this.f5548b[(e0(i5) * 5) + 1] & 67108864) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L0(int i5, int i6, int i7) {
        if (i6 > 0) {
            int i8 = this.f5558l;
            int i9 = i5 + i6;
            x0(i9, i7);
            this.f5557k = i5;
            this.f5558l = i8 + i6;
            j3.k.o(this.f5549c, null, i5, i9);
            int i10 = this.f5556j;
            if (i10 >= i5) {
                this.f5556j = i10 - i6;
            }
        }
    }

    private final int M(int i5, int i6, int i7) {
        return i5 < 0 ? (i7 - i6) + i5 + 1 : i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int N(int i5) {
        return O(this.f5548b, e0(i5));
    }

    private final int N0() {
        int iX = (X() - this.f5554h) - this.f5563q.g();
        this.f5567u = iX;
        return iX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O(int[] iArr, int i5) {
        return i5 >= X() ? this.f5549c.length - this.f5558l : M(iArr[(i5 * 5) + 4], this.f5558l, this.f5549c.length);
    }

    private final void O0() {
        this.f5563q.h((X() - this.f5554h) - this.f5567u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int P(int i5) {
        return i5 + (this.f5558l * (i5 < this.f5557k ? 0 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Q(int i5, int i6, int i7, int i8) {
        return i5 > i6 ? -(((i8 - i7) - i5) + 1) : i5;
    }

    private final void V(int i5, int i6, int i7) {
        int iF0 = F0(i5, this.f5553g);
        while (i7 < i6) {
            this.f5548b[(e0(i7) * 5) + 2] = iF0;
            int iO = w3.o(this.f5548b, e0(i7)) + i7;
            V(i7, iO, i7 + 1);
            i7 = iO;
        }
    }

    private final int X() {
        return this.f5548b.length / 5;
    }

    private final int X0(int[] iArr, int i5) {
        return i5 >= X() ? this.f5549c.length - this.f5558l : M(w3.t(iArr, i5), this.f5558l, this.f5549c.length);
    }

    private final int e0(int i5) {
        return i5 + (this.f5554h * (i5 < this.f5553g ? 0 : 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    private final void f1(int i5, Object obj, boolean z4, Object obj2) {
        int iO;
        int i6 = this.f5568v;
        Object[] objArr = this.f5560n > 0;
        this.f5564r.h(this.f5561o);
        if (objArr == true) {
            int i7 = this.f5566t;
            int iO2 = O(this.f5548b, e0(i7));
            m0(1);
            this.f5555i = iO2;
            this.f5556j = iO2;
            int iE0 = e0(i7);
            l.a aVar = l.f5366a;
            ?? r12 = obj != aVar.a() ? 1 : 0;
            ?? r13 = (z4 || obj2 == aVar.a()) ? 0 : 1;
            int iQ = Q(iO2, this.f5557k, this.f5558l, this.f5549c.length);
            if (iQ >= 0 && this.f5559m < i7) {
                iQ = -(((this.f5549c.length - this.f5558l) - iQ) + 1);
            }
            w3.p(this.f5548b, iE0, i5, z4, r12, r13, this.f5568v, iQ);
            int i8 = (z4 ? 1 : 0) + r12 + r13;
            if (i8 > 0) {
                n0(i8, i7);
                Object[] objArr2 = this.f5549c;
                int i9 = this.f5555i;
                if (z4) {
                    objArr2[i9] = obj2;
                    i9++;
                }
                if (r12 != 0) {
                    objArr2[i9] = obj;
                    i9++;
                }
                if (r13 != 0) {
                    objArr2[i9] = obj2;
                    i9++;
                }
                this.f5555i = i9;
            }
            this.f5561o = 0;
            iO = i7 + 1;
            this.f5568v = i7;
            this.f5566t = iO;
            if (i6 >= 0) {
                b1(i6);
            }
        } else {
            this.f5562p.h(i6);
            O0();
            int i10 = this.f5566t;
            int iE02 = e0(i10);
            if (!v3.n.a(obj2, l.f5366a.a())) {
                if (z4) {
                    p1(obj2);
                } else {
                    l1(obj2);
                }
            }
            this.f5555i = X0(this.f5548b, iE02);
            this.f5556j = O(this.f5548b, e0(this.f5566t + 1));
            int[] iArr = this.f5548b;
            this.f5561o = iArr[(iE02 * 5) + 1] & 67108863;
            this.f5568v = i10;
            this.f5566t = i10 + 1;
            iO = i10 + w3.o(iArr, iE02);
        }
        this.f5567u = iO;
    }

    private final void k1(int i5, int i6) {
        b bVar;
        int iA;
        b bVar2;
        int iA2;
        int i7;
        int iX = X() - this.f5554h;
        if (i5 >= i6) {
            for (int iQ = w3.q(this.f5550d, i6, iX); iQ < this.f5550d.size() && (iA = (bVar = (b) this.f5550d.get(iQ)).a()) >= 0; iQ++) {
                bVar.c(-(iX - iA));
            }
            return;
        }
        for (int iQ2 = w3.q(this.f5550d, i5, iX); iQ2 < this.f5550d.size() && (iA2 = (bVar2 = (b) this.f5550d.get(iQ2)).a()) < 0 && (i7 = iA2 + iX) < i6; iQ2++) {
            bVar2.c(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(int i5) {
        if (i5 > 0) {
            int i6 = this.f5566t;
            v0(i6);
            int i7 = this.f5553g;
            int i8 = this.f5554h;
            int[] iArr = this.f5548b;
            int length = iArr.length / 5;
            int i9 = length - i8;
            if (i8 < i5) {
                int iMax = Math.max(Math.max(length * 2, i9 + i5), 32);
                int[] iArr2 = new int[iMax * 5];
                int i10 = iMax - i9;
                j3.k.e(iArr, iArr2, 0, 0, i7 * 5);
                j3.k.e(iArr, iArr2, (i7 + i10) * 5, (i8 + i7) * 5, length * 5);
                this.f5548b = iArr2;
                i8 = i10;
            }
            int i11 = this.f5567u;
            if (i11 >= i7) {
                this.f5567u = i11 + i5;
            }
            int i12 = i7 + i5;
            this.f5553g = i12;
            this.f5554h = i8 - i5;
            int iQ = Q(i9 > 0 ? N(i6 + i5) : 0, this.f5559m >= i7 ? this.f5557k : 0, this.f5558l, this.f5549c.length);
            for (int i13 = i7; i13 < i12; i13++) {
                this.f5548b[(i13 * 5) + 4] = iQ;
            }
            int i14 = this.f5559m;
            if (i14 >= i7) {
                this.f5559m = i14 + i5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m1(int i5) {
        if (i5 >= 0) {
            i.c0 c0VarC = this.f5570x;
            if (c0VarC == null) {
                c0VarC = r2.c(null, 1, null);
                this.f5570x = c0VarC;
            }
            r2.a(c0VarC, i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(int i5, int i6) {
        if (i5 > 0) {
            x0(this.f5555i, i6);
            int i7 = this.f5557k;
            int i8 = this.f5558l;
            if (i8 < i5) {
                Object[] objArr = this.f5549c;
                int length = objArr.length;
                int i9 = length - i8;
                int iMax = Math.max(Math.max(length * 2, i9 + i5), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i10 = 0; i10 < iMax; i10++) {
                    objArr2[i10] = null;
                }
                int i11 = iMax - i9;
                int i12 = i8 + i7;
                System.arraycopy(objArr, 0, objArr2, 0, i7);
                System.arraycopy(objArr, i12, objArr2, i7 + i11, length - i12);
                this.f5549c = objArr2;
                i8 = i11;
            }
            int i13 = this.f5556j;
            if (i13 >= i7) {
                this.f5556j = i13 + i5;
            }
            this.f5557k = i7 + i5;
            this.f5558l = i8 - i5;
        }
    }

    private final void n1(int i5, i.c0 c0Var) {
        int iE0 = e0(i5);
        boolean zG = G(i5);
        int[] iArr = this.f5548b;
        if (((iArr[(iE0 * 5) + 1] & 67108864) != 0) != zG) {
            w3.v(iArr, iE0, zG);
            int iC0 = C0(i5);
            if (iC0 >= 0) {
                r2.a(c0Var, iC0);
            }
        }
    }

    private final void o1(int[] iArr, int i5, int i6) {
        iArr[(i5 * 5) + 4] = Q(i6, this.f5557k, this.f5558l, this.f5549c.length);
    }

    public static /* synthetic */ void r0(x3 x3Var, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i5 = x3Var.f5568v;
        }
        x3Var.q0(i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void r1(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r4.e0(r5)
            int[] r1 = r4.f5548b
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
            if (r3 != 0) goto L31
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Updating the node of a group at "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = " that was not created with as a node group"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            v.v.t(r5)
        L31:
            java.lang.Object[] r5 = r4.f5549c
            int[] r1 = r4.f5548b
            int r0 = r4.B0(r1, r0)
            int r0 = r4.P(r0)
            r5[r0] = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x3.r1(int, java.lang.Object):void");
    }

    private final void s0(int i5, int i6, int i7) {
        b bVar;
        int iC;
        int i8 = i7 + i5;
        int iB0 = b0();
        int iQ = w3.q(this.f5550d, i5, iB0);
        ArrayList arrayList = new ArrayList();
        if (iQ >= 0) {
            while (iQ < this.f5550d.size() && (iC = C((bVar = (b) this.f5550d.get(iQ)))) >= i5 && iC < i8) {
                arrayList.add(bVar);
            }
        }
        int i9 = i6 - i5;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar2 = (b) arrayList.get(i10);
            int iC2 = C(bVar2) + i9;
            if (iC2 >= this.f5553g) {
                bVar2.c(-(iB0 - iC2));
            } else {
                bVar2.c(iC2);
            }
            this.f5550d.add(w3.q(this.f5550d, iC2, iB0), bVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v0(int i5) {
        int i6 = this.f5554h;
        int i7 = this.f5553g;
        if (i7 != i5) {
            if (!this.f5550d.isEmpty()) {
                k1(i7, i5);
            }
            if (i6 > 0) {
                int[] iArr = this.f5548b;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                int i10 = i7 * 5;
                if (i5 < i7) {
                    j3.k.e(iArr, iArr, i9 + i8, i8, i10);
                } else {
                    j3.k.e(iArr, iArr, i10, i10 + i9, i8 + i9);
                }
            }
            if (i5 < i7) {
                i7 = i5 + i6;
            }
            int iX = X();
            if (!(i7 < iX)) {
                v.t("Check failed");
            }
            while (i7 < iX) {
                int i11 = (i7 * 5) + 2;
                int i12 = this.f5548b[i11];
                int iF0 = F0(E0(i12), i5);
                if (iF0 != i12) {
                    this.f5548b[i11] = iF0;
                }
                i7++;
                if (i7 == i5) {
                    i7 += i6;
                }
            }
        }
        this.f5553g = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0(int i5, int i6) {
        int i7 = this.f5558l;
        int i8 = this.f5557k;
        int i9 = this.f5559m;
        if (i8 != i5) {
            Object[] objArr = this.f5549c;
            if (i5 < i8) {
                System.arraycopy(objArr, i5, objArr, i5 + i7, i8 - i5);
            } else {
                int i10 = i8 + i7;
                System.arraycopy(objArr, i10, objArr, i8, (i5 + i7) - i10);
            }
        }
        int iMin = Math.min(i6 + 1, b0());
        if (i9 != iMin) {
            int length = this.f5549c.length - i7;
            if (iMin < i9) {
                int iE0 = e0(iMin);
                int iE02 = e0(i9);
                int i11 = this.f5553g;
                while (iE0 < iE02) {
                    int i12 = (iE0 * 5) + 4;
                    int i13 = this.f5548b[i12];
                    if (!(i13 >= 0)) {
                        v.t("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f5548b[i12] = -((length - i13) + 1);
                    iE0++;
                    if (iE0 == i11) {
                        iE0 += this.f5554h;
                    }
                }
            } else {
                int iE03 = e0(i9);
                int iE04 = e0(iMin);
                while (iE03 < iE04) {
                    int i14 = (iE03 * 5) + 4;
                    int i15 = this.f5548b[i14];
                    if (!(i15 < 0)) {
                        v.t("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f5548b[i14] = i15 + length + 1;
                    iE03++;
                    if (iE03 == this.f5553g) {
                        iE03 += this.f5554h;
                    }
                }
            }
            this.f5559m = iMin;
        }
        this.f5557k = i5;
    }

    public final void A(int i5) {
        boolean z4 = false;
        if (!(i5 >= 0)) {
            v.t("Cannot seek backwards");
        }
        if (!(this.f5560n <= 0)) {
            o2.b("Cannot call seek() while inserting");
        }
        if (i5 == 0) {
            return;
        }
        int i6 = this.f5566t + i5;
        if (i6 >= this.f5568v && i6 <= this.f5567u) {
            z4 = true;
        }
        if (!z4) {
            v.t("Cannot seek outside the current group (" + this.f5568v + '-' + this.f5567u + ')');
        }
        this.f5566t = i6;
        int iO = O(this.f5548b, e0(i6));
        this.f5555i = iO;
        this.f5556j = iO;
    }

    public final int A0(int i5) {
        return this.f5548b[(e0(i5) * 5) + 1] & 67108863;
    }

    public final b B(int i5) {
        ArrayList arrayList = this.f5550d;
        int iS = w3.s(arrayList, i5, b0());
        if (iS >= 0) {
            return (b) arrayList.get(iS);
        }
        if (i5 > this.f5553g) {
            i5 = -(b0() - i5);
        }
        b bVar = new b(i5);
        arrayList.add(-(iS + 1), bVar);
        return bVar;
    }

    public final int C(b bVar) {
        int iA = bVar.a();
        return iA < 0 ? b0() + iA : iA;
    }

    public final int C0(int i5) {
        return D0(this.f5548b, i5);
    }

    public final void D(b bVar, Object obj) {
        if (!(this.f5560n == 0)) {
            v.t("Can only append a slot if not current inserting");
        }
        int i5 = this.f5555i;
        int i6 = this.f5556j;
        int iC = C(bVar);
        int iO = O(this.f5548b, e0(iC + 1));
        this.f5555i = iO;
        this.f5556j = iO;
        n0(1, iC);
        if (i5 >= iO) {
            i5++;
            i6++;
        }
        this.f5549c[iO] = obj;
        this.f5555i = i5;
        this.f5556j = i6;
    }

    public final void F() {
        int i5 = this.f5560n;
        this.f5560n = i5 + 1;
        if (i5 == 0) {
            O0();
        }
    }

    public final Object H(int i5) {
        int iP = P(i5);
        Object[] objArr = this.f5549c;
        Object obj = objArr[iP];
        objArr[iP] = l.f5366a.a();
        return obj;
    }

    public final void J(boolean z4) {
        this.f5569w = true;
        if (z4 && this.f5562p.f5201b == 0) {
            v0(b0());
            x0(this.f5549c.length - this.f5558l, this.f5553g);
            I();
            H0();
        }
        this.f5547a.h(this, this.f5548b, this.f5553g, this.f5549c, this.f5557k, this.f5550d, this.f5551e, this.f5552f);
    }

    public final boolean J0() {
        if (!(this.f5560n == 0)) {
            v.t("Cannot remove group while inserting");
        }
        int i5 = this.f5566t;
        int i6 = this.f5555i;
        int iO = O(this.f5548b, e0(i5));
        int iT0 = T0();
        b1(this.f5568v);
        i.c0 c0Var = this.f5570x;
        if (c0Var != null) {
            while (r2.d(c0Var) && r2.e(c0Var) >= i5) {
                r2.f(c0Var);
            }
        }
        boolean zK0 = K0(i5, this.f5566t - i5);
        L0(iO, this.f5555i - iO, i5 - 1);
        this.f5566t = i5;
        this.f5555i = i6;
        this.f5561o -= iT0;
        return zK0;
    }

    public final void M0() {
        if (!(this.f5560n == 0)) {
            v.t("Cannot reset when inserting");
        }
        H0();
        this.f5566t = 0;
        this.f5567u = X() - this.f5554h;
        this.f5555i = 0;
        this.f5556j = 0;
        this.f5561o = 0;
    }

    public final void P0(b bVar) {
        A(bVar.e(this) - this.f5566t);
    }

    public final Object Q0(int i5, int i6, Object obj) {
        int iP = P(Y0(i5, i6));
        Object[] objArr = this.f5549c;
        Object obj2 = objArr[iP];
        objArr[iP] = obj;
        return obj2;
    }

    public final int R() {
        i.j0 j0Var;
        boolean z4 = this.f5560n > 0;
        int i5 = this.f5566t;
        int i6 = this.f5567u;
        int i7 = this.f5568v;
        int iE0 = e0(i7);
        int i8 = this.f5561o;
        int i9 = i5 - i7;
        int i10 = (iE0 * 5) + 1;
        boolean z5 = (this.f5548b[i10] & 1073741824) != 0;
        if (z4) {
            i.d0 d0Var = this.f5565s;
            if (d0Var != null && (j0Var = (i.j0) d0Var.b(i7)) != null) {
                Object[] objArr = j0Var.f2643a;
                int i11 = j0Var.f2644b;
                for (int i12 = 0; i12 < i11; i12++) {
                    G0(objArr[i12]);
                }
            }
            w3.w(this.f5548b, iE0, i9);
            w3.y(this.f5548b, iE0, i8);
            this.f5561o = this.f5564r.g() + (z5 ? 1 : i8);
            int iD0 = D0(this.f5548b, i7);
            this.f5568v = iD0;
            int iB0 = iD0 < 0 ? b0() : e0(iD0 + 1);
            int iO = iB0 >= 0 ? O(this.f5548b, iB0) : 0;
            this.f5555i = iO;
            this.f5556j = iO;
            return i8;
        }
        if (!(i5 == i6)) {
            v.t("Expected to be at the end of a group");
        }
        int iO2 = w3.o(this.f5548b, iE0);
        int[] iArr = this.f5548b;
        int i13 = iArr[i10] & 67108863;
        w3.w(iArr, iE0, i9);
        w3.y(this.f5548b, iE0, i8);
        int iG = this.f5562p.g();
        N0();
        this.f5568v = iG;
        int iD02 = D0(this.f5548b, i7);
        int iG2 = this.f5564r.g();
        this.f5561o = iG2;
        if (iD02 == iG) {
            this.f5561o = iG2 + (z5 ? 0 : i8 - i13);
            return i8;
        }
        int i14 = i9 - iO2;
        int i15 = z5 ? 0 : i8 - i13;
        if (i14 != 0 || i15 != 0) {
            while (iD02 != 0 && iD02 != iG && (i15 != 0 || i14 != 0)) {
                int iE02 = e0(iD02);
                if (i14 != 0) {
                    w3.w(this.f5548b, iE02, w3.o(this.f5548b, iE02) + i14);
                }
                if (i15 != 0) {
                    int[] iArr2 = this.f5548b;
                    w3.y(iArr2, iE02, (iArr2[(iE02 * 5) + 1] & 67108863) + i15);
                }
                int[] iArr3 = this.f5548b;
                if ((iArr3[(iE02 * 5) + 1] & 1073741824) != 0) {
                    i15 = 0;
                }
                iD02 = D0(iArr3, iD02);
            }
        }
        this.f5561o += i15;
        return i8;
    }

    public final void R0(Object obj) {
        if (!(this.f5555i <= this.f5556j)) {
            v.t("Writing to an invalid slot");
        }
        this.f5549c[P(this.f5555i - 1)] = obj;
    }

    public final void S() {
        if (!(this.f5560n > 0)) {
            o2.b("Unbalanced begin/end insert");
        }
        int i5 = this.f5560n - 1;
        this.f5560n = i5;
        if (i5 == 0) {
            if (!(this.f5564r.f5201b == this.f5562p.f5201b)) {
                v.t("startGroup/endGroup mismatch while inserting");
            }
            N0();
        }
    }

    public final Object S0() {
        if (this.f5560n > 0) {
            n0(1, this.f5568v);
        }
        Object[] objArr = this.f5549c;
        int i5 = this.f5555i;
        this.f5555i = i5 + 1;
        return objArr[P(i5)];
    }

    public final void T(int i5) {
        boolean z4 = false;
        if (!(this.f5560n <= 0)) {
            v.t("Cannot call ensureStarted() while inserting");
        }
        int i6 = this.f5568v;
        if (i6 != i5) {
            if (i5 >= i6 && i5 < this.f5567u) {
                z4 = true;
            }
            if (!z4) {
                v.t("Started group at " + i5 + " must be a subgroup of the group at " + i6);
            }
            int i7 = this.f5566t;
            int i8 = this.f5555i;
            int i9 = this.f5556j;
            this.f5566t = i5;
            d1();
            this.f5566t = i7;
            this.f5555i = i8;
            this.f5556j = i9;
        }
    }

    public final int T0() {
        int iE0 = e0(this.f5566t);
        int iO = this.f5566t + w3.o(this.f5548b, iE0);
        this.f5566t = iO;
        this.f5555i = O(this.f5548b, e0(iO));
        int i5 = this.f5548b[(iE0 * 5) + 1];
        if ((1073741824 & i5) != 0) {
            return 1;
        }
        return i5 & 67108863;
    }

    public final void U(b bVar) {
        T(bVar.e(this));
    }

    public final void U0() {
        int i5 = this.f5567u;
        this.f5566t = i5;
        this.f5555i = O(this.f5548b, e0(i5));
    }

    public final Object V0(int i5, int i6) {
        int iX0 = X0(this.f5548b, e0(i5));
        int iO = O(this.f5548b, e0(i5 + 1));
        int i7 = i6 + iX0;
        if (iX0 > i7 || i7 >= iO) {
            return l.f5366a.a();
        }
        return this.f5549c[P(i7)];
    }

    public final void W(int i5, u3.p pVar) {
        int i6;
        int i7;
        b bVarA;
        u3.p pVar2 = pVar;
        int iC0 = C0(i5);
        int iB0 = b0();
        int iH0 = h0(i5) + i5;
        v3.h hVar = null;
        int i8 = i5;
        i.e0 e0VarB = null;
        i.c0 c0Var = null;
        while (i8 < iH0) {
            int iN = N(i8);
            int i9 = i8 + 1;
            int iN2 = N(i9);
            while (true) {
                i6 = 0;
                if (iN >= iN2) {
                    break;
                }
                Object obj = this.f5549c[P(iN)];
                if ((obj instanceof n3) && (bVarA = ((n3) obj).a()) != null && bVarA.b()) {
                    int iC = C(bVarA);
                    if (e0VarB == null) {
                        e0VarB = i.p.b();
                    }
                    if (c0Var == null) {
                        c0Var = new i.c0(i6, 1, hVar);
                    }
                    e0VarB.g(iC);
                    c0Var.f(iC);
                    c0Var.f(iN);
                } else {
                    pVar2.f(Integer.valueOf(iN), obj);
                }
                iN++;
            }
            int iC02 = i9 < iB0 ? C0(i9) : -1;
            if (iC02 != i8) {
                while (true) {
                    if (c0Var == null || e0VarB == null || !e0VarB.r(i8)) {
                        i7 = iB0;
                    } else {
                        int i10 = c0Var.f2579b;
                        int i11 = i10 / 2;
                        int i12 = i6;
                        int i13 = i12;
                        while (i13 < i11) {
                            int i14 = i13 * 2;
                            int i15 = iB0;
                            int iB = c0Var.b(i14);
                            if (iB == i8) {
                                int iB2 = c0Var.b(i14 + 1);
                                pVar2.f(Integer.valueOf(iB2), this.f5549c[P(iB2)]);
                            } else if (i14 != i12) {
                                int i16 = i12 + 1;
                                c0Var.l(i12, iB);
                                i12 += 2;
                                c0Var.l(i16, c0Var.b(i14 + 1));
                            } else {
                                i12 += 2;
                            }
                            i13++;
                            pVar2 = pVar;
                            iB0 = i15;
                        }
                        i7 = iB0;
                        if (i12 != i10) {
                            c0Var.k(i12, i10);
                        }
                    }
                    if (i8 == i5 || iC0 == iC02) {
                        break;
                    }
                    i8 = iC0;
                    iB0 = i7;
                    i6 = 0;
                    iC0 = C0(iC0);
                    pVar2 = pVar;
                }
            } else {
                i7 = iB0;
            }
            pVar2 = pVar;
            iC0 = iC02;
            i8 = i9;
            iB0 = i7;
            hVar = null;
        }
    }

    public final Object W0(b bVar, int i5) {
        return V0(C(bVar), i5);
    }

    public final boolean Y() {
        return this.f5569w;
    }

    public final int Y0(int i5, int i6) {
        int iX0 = X0(this.f5548b, e0(i5));
        int i7 = iX0 + i6;
        if (!(i7 >= iX0 && i7 < O(this.f5548b, e0(i5 + 1)))) {
            v.t("Write to an invalid slot index " + i6 + " for group " + i5);
        }
        return i7;
    }

    public final int Z() {
        return this.f5566t;
    }

    public final int Z0(int i5) {
        return O(this.f5548b, e0(i5 + 1));
    }

    public final int a0() {
        return this.f5568v;
    }

    public final int a1(int i5) {
        return X0(this.f5548b, e0(i5));
    }

    public final int b0() {
        return X() - this.f5554h;
    }

    public final d1 b1(int i5) {
        b bVarI1;
        HashMap map = this.f5551e;
        if (map == null || (bVarI1 = i1(i5)) == null) {
            return null;
        }
        return (d1) map.get(bVarI1);
    }

    public final u3 c0() {
        return this.f5547a;
    }

    public final void c1(int i5, Object obj, Object obj2) {
        f1(i5, obj, false, obj2);
    }

    public final Object d0(int i5) {
        int iE0 = e0(i5);
        int[] iArr = this.f5548b;
        return (iArr[(iE0 * 5) + 1] & 268435456) != 0 ? this.f5549c[E(iArr, iE0)] : l.f5366a.a();
    }

    public final void d1() {
        if (!(this.f5560n == 0)) {
            v.t("Key must be supplied when inserting");
        }
        l.a aVar = l.f5366a;
        f1(0, aVar.a(), false, aVar.a());
    }

    public final void e1(int i5, Object obj) {
        f1(i5, obj, false, l.f5366a.a());
    }

    public final int f0(int i5) {
        return this.f5548b[e0(i5) * 5];
    }

    public final Object g0(int i5) {
        int iE0 = e0(i5);
        int[] iArr = this.f5548b;
        if ((iArr[(iE0 * 5) + 1] & 536870912) != 0) {
            return this.f5549c[w3.r(iArr, iE0)];
        }
        return null;
    }

    public final void g1(int i5, Object obj) {
        f1(i5, obj, true, l.f5366a.a());
    }

    public final int h0(int i5) {
        return w3.o(this.f5548b, e0(i5));
    }

    public final void h1(int i5) {
        if (!(i5 > 0)) {
            v.t("Check failed");
        }
        int i6 = this.f5568v;
        int iX0 = X0(this.f5548b, e0(i6));
        int iO = O(this.f5548b, e0(i6 + 1)) - i5;
        if (!(iO >= iX0)) {
            v.t("Check failed");
        }
        L0(iO, i5, i6);
        int i7 = this.f5555i;
        if (i7 >= iX0) {
            this.f5555i = i7 - i5;
        }
    }

    public final int i0(int i5) {
        i.j0 j0Var;
        int iA1 = this.f5555i - a1(i5);
        i.d0 d0Var = this.f5565s;
        return iA1 + ((d0Var == null || (j0Var = (i.j0) d0Var.b(i5)) == null) ? 0 : j0Var.d());
    }

    public final b i1(int i5) {
        if (i5 < 0 || i5 >= b0()) {
            return null;
        }
        return w3.n(this.f5550d, i5, b0());
    }

    public final boolean j0(int i5) {
        return k0(i5, this.f5566t);
    }

    public final Object j1(Object obj) {
        if (this.f5560n <= 0 || this.f5555i == this.f5557k) {
            return G0(obj);
        }
        i.d0 d0Var = this.f5565s;
        v3.h hVar = null;
        int i5 = 1;
        int i6 = 0;
        if (d0Var == null) {
            d0Var = new i.d0(i6, i5, hVar);
        }
        this.f5565s = d0Var;
        int i7 = this.f5568v;
        Object objB = d0Var.b(i7);
        if (objB == null) {
            objB = new i.j0(i6, i5, hVar);
            d0Var.q(i7, objB);
        }
        ((i.j0) objB).k(obj);
        return l.f5366a.a();
    }

    public final boolean k0(int i5, int i6) {
        int iB;
        int iX;
        if (i6 == this.f5568v) {
            iX = this.f5567u;
        } else if (i6 <= this.f5562p.f(0) && (iB = this.f5562p.b(i6)) >= 0) {
            iX = (X() - this.f5554h) - this.f5563q.d(iB);
        } else {
            int iH0 = h0(i6);
            iX = iH0 + i6;
        }
        return i5 > i6 && i5 < iX;
    }

    public final boolean l0(int i5) {
        int i6 = this.f5568v;
        if (i5 <= i6 || i5 >= this.f5567u) {
            return i6 == 0 && i5 == 0;
        }
        return true;
    }

    public final void l1(Object obj) {
        int iE0 = e0(this.f5566t);
        if (!((this.f5548b[(iE0 * 5) + 1] & 268435456) != 0)) {
            v.t("Updating the data of a group that was not created with a data slot");
        }
        this.f5549c[P(E(this.f5548b, iE0))] = obj;
    }

    public final boolean o0() {
        int i5 = this.f5566t;
        return i5 < this.f5567u && (this.f5548b[(e0(i5) * 5) + 1] & 1073741824) != 0;
    }

    public final boolean p0(int i5) {
        return (this.f5548b[(e0(i5) * 5) + 1] & 1073741824) != 0;
    }

    public final void p1(Object obj) {
        r1(this.f5566t, obj);
    }

    public final void q0(int i5) {
        int iE0 = e0(i5);
        int[] iArr = this.f5548b;
        int i6 = (iE0 * 5) + 1;
        if ((iArr[i6] & 134217728) != 0) {
            return;
        }
        w3.x(iArr, iE0, true);
        if ((this.f5548b[i6] & 67108864) != 0) {
            return;
        }
        m1(C0(i5));
    }

    public final void q1(b bVar, Object obj) {
        r1(bVar.e(this), obj);
    }

    public final void s1() {
        this.f5551e = this.f5547a.r();
        this.f5552f = this.f5547a.m();
    }

    public final List t0(u3 u3Var, int i5, boolean z4) {
        if (!(this.f5560n > 0)) {
            v.t("Check failed");
        }
        if (i5 != 0 || this.f5566t != 0 || this.f5547a.o() != 0 || w3.o(u3Var.n(), i5) != u3Var.o()) {
            x3 x3VarX = u3Var.x();
            try {
                List listB = f5545y.b(x3VarX, i5, this, true, true, z4);
                x3VarX.J(true);
                return listB;
            } catch (Throwable th) {
                x3VarX.J(false);
                throw th;
            }
        }
        int[] iArr = this.f5548b;
        Object[] objArr = this.f5549c;
        ArrayList arrayList = this.f5550d;
        HashMap map = this.f5551e;
        i.d0 d0Var = this.f5552f;
        int[] iArrN = u3Var.n();
        int iO = u3Var.o();
        Object[] objArrP = u3Var.p();
        int iQ = u3Var.q();
        HashMap mapR = u3Var.r();
        i.d0 d0VarM = u3Var.m();
        this.f5548b = iArrN;
        this.f5549c = objArrP;
        this.f5550d = u3Var.l();
        this.f5553g = iO;
        this.f5554h = (iArrN.length / 5) - iO;
        this.f5557k = iQ;
        this.f5558l = objArrP.length - iQ;
        this.f5559m = iO;
        this.f5551e = mapR;
        this.f5552f = d0VarM;
        u3Var.z(iArr, 0, objArr, 0, arrayList, map, d0Var);
        return this.f5550d;
    }

    public String toString() {
        return "SlotWriter(current = " + this.f5566t + " end=" + this.f5567u + " size = " + b0() + " gap=" + this.f5553g + '-' + (this.f5553g + this.f5554h) + ')';
    }

    public final void u0(int i5) {
        boolean z4 = true;
        if (!(this.f5560n == 0)) {
            v.t("Cannot move a group while inserting");
        }
        if (!(i5 >= 0)) {
            v.t("Parameter offset is out of bounds");
        }
        if (i5 == 0) {
            return;
        }
        int i6 = this.f5566t;
        int i7 = this.f5568v;
        int i8 = this.f5567u;
        int iO = i6;
        for (int i9 = i5; i9 > 0; i9--) {
            iO += w3.o(this.f5548b, e0(iO));
            if (!(iO <= i8)) {
                v.t("Parameter offset is out of bounds");
            }
        }
        int iO2 = w3.o(this.f5548b, e0(iO));
        int iO3 = O(this.f5548b, e0(this.f5566t));
        int iO4 = O(this.f5548b, e0(iO));
        int i10 = iO + iO2;
        int iO5 = O(this.f5548b, e0(i10));
        int i11 = iO5 - iO4;
        n0(i11, Math.max(this.f5566t - 1, 0));
        m0(iO2);
        int[] iArr = this.f5548b;
        int iE0 = e0(i10) * 5;
        j3.k.e(iArr, iArr, e0(i6) * 5, iE0, (iO2 * 5) + iE0);
        if (i11 > 0) {
            Object[] objArr = this.f5549c;
            int iP = P(iO4 + i11);
            System.arraycopy(objArr, iP, objArr, iO3, P(iO5 + i11) - iP);
        }
        int i12 = iO4 + i11;
        int i13 = i12 - iO3;
        int i14 = this.f5557k;
        int i15 = this.f5558l;
        int length = this.f5549c.length;
        int i16 = this.f5559m;
        int i17 = i6 + iO2;
        int i18 = i6;
        while (i18 < i17) {
            boolean z5 = z4;
            int iE02 = e0(i18);
            int i19 = i18;
            int i20 = i13;
            o1(iArr, iE02, Q(O(iArr, iE02) - i13, i16 < iE02 ? 0 : i14, i15, length));
            i18 = i19 + 1;
            z4 = z5;
            i13 = i20;
        }
        s0(i10, i6, iO2);
        if (K0(i10, iO2)) {
            v.t("Unexpectedly removed anchors");
        }
        V(i7, this.f5567u, i6);
        if (i11 > 0) {
            L0(i12, i11, i10 - 1);
        }
    }

    public final List w0(int i5, u3 u3Var, int i6) {
        if (!(this.f5560n <= 0 && h0(this.f5566t + i5) == 1)) {
            v.t("Check failed");
        }
        int i7 = this.f5566t;
        int i8 = this.f5555i;
        int i9 = this.f5556j;
        A(i5);
        d1();
        F();
        x3 x3VarX = u3Var.x();
        try {
            List listC = a.c(f5545y, x3VarX, i6, this, false, true, false, 32, null);
            x3VarX.J(true);
            S();
            R();
            this.f5566t = i7;
            this.f5555i = i8;
            this.f5556j = i9;
            return listC;
        } catch (Throwable th) {
            x3VarX.J(false);
            throw th;
        }
    }

    public final Object y0(int i5) {
        int iE0 = e0(i5);
        int[] iArr = this.f5548b;
        if ((iArr[(iE0 * 5) + 1] & 1073741824) != 0) {
            return this.f5549c[P(B0(iArr, iE0))];
        }
        return null;
    }

    public final Object z0(b bVar) {
        return y0(bVar.e(this));
    }
}
