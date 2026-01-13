package z;

import java.util.Arrays;
import java.util.ListIterator;
import v.o2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f extends c implements y.e {

    /* renamed from: n, reason: collision with root package name */
    private final Object[] f6219n;

    /* renamed from: o, reason: collision with root package name */
    private final Object[] f6220o;

    /* renamed from: p, reason: collision with root package name */
    private final int f6221p;

    /* renamed from: q, reason: collision with root package name */
    private final int f6222q;

    public f(Object[] objArr, Object[] objArr2, int i5, int i6) {
        this.f6219n = objArr;
        this.f6220o = objArr2;
        this.f6221p = i5;
        this.f6222q = i6;
        if (!(size() > 32)) {
            o2.a("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        c0.a.a(size() - n.d(size()) <= y3.g.h(objArr2.length, 32));
    }

    private final Object[] h(int i5) {
        if (r() <= i5) {
            return this.f6220o;
        }
        Object[] objArr = this.f6219n;
        for (int i6 = this.f6222q; i6 > 0; i6 -= 5) {
            Object[] objArr2 = objArr[n.a(i5, i6)];
            v3.n.c(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] j(Object[] objArr, int i5, int i6, Object obj, e eVar) {
        Object[] objArrCopyOf;
        int iA = n.a(i6, i5);
        if (i5 == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                v3.n.d(objArrCopyOf, "copyOf(...)");
            }
            j3.k.g(objArr, objArrCopyOf, iA + 1, iA, 31);
            eVar.b(objArr[31]);
            objArrCopyOf[iA] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        v3.n.d(objArrCopyOf2, "copyOf(...)");
        int i7 = i5 - 5;
        Object obj2 = objArr[iA];
        v3.n.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = j((Object[]) obj2, i7, i6, obj, eVar);
        while (true) {
            iA++;
            if (iA >= 32 || objArrCopyOf2[iA] == null) {
                break;
            }
            Object obj3 = objArr[iA];
            v3.n.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iA] = j((Object[]) obj3, i7, 0, eVar.a(), eVar);
        }
        return objArrCopyOf2;
    }

    private final f k(Object[] objArr, int i5, Object obj) {
        int size = size() - r();
        Object[] objArrCopyOf = Arrays.copyOf(this.f6220o, 32);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        if (size < 32) {
            j3.k.g(this.f6220o, objArrCopyOf, i5 + 1, i5, size);
            objArrCopyOf[i5] = obj;
            return new f(objArr, objArrCopyOf, size() + 1, this.f6222q);
        }
        Object[] objArr2 = this.f6220o;
        Object obj2 = objArr2[31];
        j3.k.g(objArr2, objArrCopyOf, i5 + 1, i5, size - 1);
        objArrCopyOf[i5] = obj;
        return n(objArr, objArrCopyOf, n.c(obj2));
    }

    private final Object[] l(Object[] objArr, int i5, int i6, e eVar) {
        Object[] objArrL;
        int iA = n.a(i6, i5);
        if (i5 == 5) {
            eVar.b(objArr[iA]);
            objArrL = null;
        } else {
            Object obj = objArr[iA];
            v3.n.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrL = l((Object[]) obj, i5 - 5, i6, eVar);
        }
        if (objArrL == null && iA == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iA] = objArrL;
        return objArrCopyOf;
    }

    private final y.e m(Object[] objArr, int i5, int i6) {
        if (i6 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                v3.n.d(objArr, "copyOf(...)");
            }
            return new l(objArr);
        }
        e eVar = new e(null);
        Object[] objArrL = l(objArr, i6, i5 - 1, eVar);
        v3.n.b(objArrL);
        Object objA = eVar.a();
        v3.n.c(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objA;
        if (objArrL[1] != null) {
            return new f(objArrL, objArr2, i5, i6);
        }
        Object obj = objArrL[0];
        v3.n.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new f((Object[]) obj, objArr2, i5, i6 - 5);
    }

    private final f n(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i5 = this.f6222q;
        if (size <= (1 << i5)) {
            return new f(o(objArr, i5, objArr2), objArr3, size() + 1, this.f6222q);
        }
        Object[] objArrC = n.c(objArr);
        int i6 = this.f6222q + 5;
        return new f(o(objArrC, i6, objArr2), objArr3, size() + 1, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object[] o(java.lang.Object[] r4, int r5, java.lang.Object[] r6) {
        /*
            r3 = this;
            int r0 = r3.size()
            int r0 = r0 + (-1)
            int r0 = z.n.a(r0, r5)
            r1 = 32
            if (r4 == 0) goto L19
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.String r2 = "copyOf(...)"
            v3.n.d(r4, r2)
            if (r4 != 0) goto L1b
        L19:
            java.lang.Object[] r4 = new java.lang.Object[r1]
        L1b:
            r1 = 5
            if (r5 != r1) goto L21
            r4[r0] = r6
            return r4
        L21:
            r2 = r4[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r5 = r5 - r1
            java.lang.Object[] r5 = r3.o(r2, r5, r6)
            r4[r0] = r5
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: z.f.o(java.lang.Object[], int, java.lang.Object[]):java.lang.Object[]");
    }

    private final Object[] p(Object[] objArr, int i5, int i6, e eVar) {
        Object[] objArrCopyOf;
        int iA = n.a(i6, i5);
        if (i5 == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                v3.n.d(objArrCopyOf, "copyOf(...)");
            }
            j3.k.g(objArr, objArrCopyOf, iA, iA + 1, 32);
            objArrCopyOf[31] = eVar.a();
            eVar.b(objArr[iA]);
            return objArrCopyOf;
        }
        int iA2 = objArr[31] == null ? n.a(r() - 1, i5) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        v3.n.d(objArrCopyOf2, "copyOf(...)");
        int i7 = i5 - 5;
        int i8 = iA + 1;
        if (i8 <= iA2) {
            while (true) {
                Object obj = objArrCopyOf2[iA2];
                v3.n.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iA2] = p((Object[]) obj, i7, 0, eVar);
                if (iA2 == i8) {
                    break;
                }
                iA2--;
            }
        }
        Object obj2 = objArrCopyOf2[iA];
        v3.n.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = p((Object[]) obj2, i7, i6, eVar);
        return objArrCopyOf2;
    }

    private final y.e q(Object[] objArr, int i5, int i6, int i7) {
        int size = size() - i5;
        c0.a.a(i7 < size);
        if (size == 1) {
            return m(objArr, i5, i6);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6220o, 32);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        int i8 = size - 1;
        if (i7 < i8) {
            j3.k.g(this.f6220o, objArrCopyOf, i7, i7 + 1, size);
        }
        objArrCopyOf[i8] = null;
        return new f(objArr, objArrCopyOf, (i5 + size) - 1, i6);
    }

    private final int r() {
        return n.d(size());
    }

    private final Object[] s(Object[] objArr, int i5, int i6, Object obj) {
        int iA = n.a(i6, i5);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        if (i5 == 0) {
            objArrCopyOf[iA] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iA];
        v3.n.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iA] = s((Object[]) obj2, i5 - 5, i6, obj);
        return objArrCopyOf;
    }

    @Override // java.util.Collection, java.util.List, y.e
    public y.e add(Object obj) {
        int size = size() - r();
        if (size >= 32) {
            return n(this.f6219n, this.f6220o, n.c(obj));
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6220o, 32);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[size] = obj;
        return new f(this.f6219n, objArrCopyOf, size() + 1, this.f6222q);
    }

    @Override // j3.a
    public int b() {
        return this.f6221p;
    }

    @Override // y.e
    public y.e e(int i5) {
        c0.d.a(i5, size());
        int iR = r();
        return i5 >= iR ? q(this.f6219n, iR, this.f6222q, i5 - iR) : q(p(this.f6219n, this.f6222q, i5, new e(this.f6220o[0])), iR, this.f6222q, 0);
    }

    @Override // y.e
    public y.e f(u3.l lVar) {
        h hVarBuilder = builder();
        hVarBuilder.I(lVar);
        return hVarBuilder.build();
    }

    @Override // j3.b, java.util.List
    public Object get(int i5) {
        c0.d.a(i5, size());
        return h(i5)[i5 & 31];
    }

    @Override // y.e
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public h builder() {
        return new h(this, this.f6219n, this.f6220o, this.f6222q);
    }

    @Override // j3.b, java.util.List
    public ListIterator listIterator(int i5) {
        c0.d.b(i5, size());
        return new i(this.f6219n, this.f6220o, i5, size(), (this.f6222q / 5) + 1);
    }

    @Override // j3.b, java.util.List
    public y.e set(int i5, Object obj) {
        c0.d.a(i5, size());
        if (r() > i5) {
            return new f(s(this.f6219n, this.f6222q, i5, obj), this.f6220o, size(), this.f6222q);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6220o, 32);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i5 & 31] = obj;
        return new f(this.f6219n, objArrCopyOf, size(), this.f6222q);
    }

    @Override // java.util.List, y.e
    public y.e add(int i5, Object obj) {
        c0.d.b(i5, size());
        if (i5 == size()) {
            return add(obj);
        }
        int iR = r();
        if (i5 >= iR) {
            return k(this.f6219n, i5 - iR, obj);
        }
        e eVar = new e(null);
        return k(j(this.f6219n, this.f6222q, i5, obj, eVar), 0, eVar.a());
    }
}
