package z;

import e3.l;
import f0.r;
import java.util.Arrays;
import java.util.ListIterator;
import v.n1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends b {

    /* renamed from: d, reason: collision with root package name */
    public final Object[] f3825d;

    /* renamed from: e, reason: collision with root package name */
    public final Object[] f3826e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3827f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3828g;

    public d(Object[] objArr, Object[] objArr2, int i4, int i5) {
        this.f3825d = objArr;
        this.f3826e = objArr2;
        this.f3827f = i4;
        this.f3828g = i5;
        if (!(a() > 32)) {
            n1.a("Trie-based persistent vector should have at least 33 elements, got " + a());
        }
        int length = objArr2.length;
    }

    public static Object[] i(Object[] objArr, int i4, int i5, Object obj, e1.a aVar) {
        Object[] objArrCopyOf;
        int iM = o1.b.m(i5, i4);
        if (i4 == 0) {
            if (iM == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                p3.g.d(objArrCopyOf, "copyOf(...)");
            }
            l.P(objArr, objArrCopyOf, iM + 1, iM, 31);
            aVar.f1112a = objArr[31];
            objArrCopyOf[iM] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        p3.g.d(objArrCopyOf2, "copyOf(...)");
        int i6 = i4 - 5;
        Object obj2 = objArr[iM];
        p3.g.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM] = i((Object[]) obj2, i6, i5, obj, aVar);
        while (true) {
            iM++;
            if (iM >= 32 || objArrCopyOf2[iM] == null) {
                break;
            }
            Object obj3 = objArr[iM];
            p3.g.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iM] = i((Object[]) obj3, i6, 0, aVar.f1112a, aVar);
        }
        return objArrCopyOf2;
    }

    public static Object[] k(Object[] objArr, int i4, int i5, e1.a aVar) {
        Object[] objArrK;
        int iM = o1.b.m(i5, i4);
        if (i4 == 5) {
            aVar.f1112a = objArr[iM];
            objArrK = null;
        } else {
            Object obj = objArr[iM];
            p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrK = k((Object[]) obj, i4 - 5, i5, aVar);
        }
        if (objArrK == null && iM == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iM] = objArrK;
        return objArrCopyOf;
    }

    public static Object[] q(Object[] objArr, int i4, int i5, Object obj) {
        int iM = o1.b.m(i5, i4);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        if (i4 == 0) {
            objArrCopyOf[iM] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iM];
        p3.g.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iM] = q((Object[]) obj2, i4 - 5, i5, obj);
        return objArrCopyOf;
    }

    @Override // e3.a
    public final int a() {
        return this.f3827f;
    }

    @Override // z.b
    public final b b(int i4, Object obj) {
        int i5 = this.f3827f;
        a.a.k(i4, i5);
        if (i4 == i5) {
            return c(obj);
        }
        int iP = p();
        Object[] objArr = this.f3825d;
        if (i4 >= iP) {
            return j(objArr, i4 - iP, obj);
        }
        e1.a aVar = new e1.a(null);
        return j(i(objArr, this.f3828g, i4, obj, aVar), 0, aVar.f1112a);
    }

    @Override // z.b
    public final b c(Object obj) {
        int iP = p();
        int i4 = this.f3827f;
        int i5 = i4 - iP;
        Object[] objArr = this.f3825d;
        Object[] objArr2 = this.f3826e;
        if (i5 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return l(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i5] = obj;
        return new d(objArr, objArrCopyOf, i4 + 1, this.f3828g);
    }

    @Override // z.b
    public final e e() {
        return new e(this, this.f3825d, this.f3826e, this.f3828g);
    }

    @Override // z.b
    public final b f(r rVar) {
        e eVar = new e(this, this.f3825d, this.f3826e, this.f3828g);
        eVar.y(rVar);
        return eVar.c();
    }

    @Override // z.b
    public final b g(int i4) {
        a.a.i(i4, this.f3827f);
        int iP = p();
        Object[] objArr = this.f3825d;
        int i5 = this.f3828g;
        return i4 >= iP ? o(objArr, iP, i5, i4 - iP) : o(n(objArr, i5, i4, new e1.a(this.f3826e[0])), iP, i5, 0);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Object[] objArr;
        a.a.i(i4, a());
        if (p() <= i4) {
            objArr = this.f3826e;
        } else {
            objArr = this.f3825d;
            for (int i5 = this.f3828g; i5 > 0; i5 -= 5) {
                Object obj = objArr[o1.b.m(i4, i5)];
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i4 & 31];
    }

    @Override // z.b
    public final b h(int i4, Object obj) {
        int i5 = this.f3827f;
        a.a.i(i4, i5);
        int iP = p();
        Object[] objArr = this.f3825d;
        Object[] objArr2 = this.f3826e;
        int i6 = this.f3828g;
        if (iP > i4) {
            return new d(q(objArr, i6, i4, obj), objArr2, i5, i6);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i4 & 31] = obj;
        return new d(objArr, objArrCopyOf, i5, i6);
    }

    public final d j(Object[] objArr, int i4, Object obj) {
        int iP = p();
        int i5 = this.f3827f;
        int i6 = i5 - iP;
        Object[] objArr2 = this.f3826e;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        if (i6 < 32) {
            l.P(objArr2, objArrCopyOf, i4 + 1, i4, i6);
            objArrCopyOf[i4] = obj;
            return new d(objArr, objArrCopyOf, i5 + 1, this.f3828g);
        }
        Object obj2 = objArr2[31];
        l.P(objArr2, objArrCopyOf, i4 + 1, i4, i6 - 1);
        objArrCopyOf[i4] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return l(objArr, objArrCopyOf, objArr3);
    }

    public final d l(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i4 = this.f3827f;
        int i5 = i4 >> 5;
        int i6 = this.f3828g;
        if (i5 <= (1 << i6)) {
            return new d(m(i6, objArr, objArr2), objArr3, i4 + 1, i6);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i7 = i6 + 5;
        return new d(m(i7, objArr4, objArr2), objArr3, i4 + 1, i7);
    }

    @Override // e3.e, java.util.List
    public final ListIterator listIterator(int i4) {
        a.a.k(i4, this.f3827f);
        return new f(this.f3825d, this.f3826e, i4, this.f3827f, (this.f3828g / 5) + 1);
    }

    public final Object[] m(int i4, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iM = o1.b.m(a() - 1, i4);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            p3.g.d(objArrCopyOf, "copyOf(...)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i4 == 5) {
            objArrCopyOf[iM] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iM] = m(i4 - 5, (Object[]) objArrCopyOf[iM], objArr2);
        return objArrCopyOf;
    }

    public final Object[] n(Object[] objArr, int i4, int i5, e1.a aVar) {
        Object[] objArrCopyOf;
        int iM = o1.b.m(i5, i4);
        if (i4 == 0) {
            if (iM == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                p3.g.d(objArrCopyOf, "copyOf(...)");
            }
            l.P(objArr, objArrCopyOf, iM, iM + 1, 32);
            objArrCopyOf[31] = aVar.f1112a;
            aVar.f1112a = objArr[iM];
            return objArrCopyOf;
        }
        int iM2 = objArr[31] == null ? o1.b.m(p() - 1, i4) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        p3.g.d(objArrCopyOf2, "copyOf(...)");
        int i6 = i4 - 5;
        int i7 = iM + 1;
        if (i7 <= iM2) {
            while (true) {
                Object obj = objArrCopyOf2[iM2];
                p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iM2] = n((Object[]) obj, i6, 0, aVar);
                if (iM2 == i7) {
                    break;
                }
                iM2--;
            }
        }
        Object obj2 = objArrCopyOf2[iM];
        p3.g.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM] = n((Object[]) obj2, i6, i5, aVar);
        return objArrCopyOf2;
    }

    public final b o(Object[] objArr, int i4, int i5, int i6) {
        int i7 = this.f3827f - i4;
        if (i7 != 1) {
            Object[] objArr2 = this.f3826e;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            int i8 = i7 - 1;
            if (i6 < i8) {
                l.P(objArr2, objArrCopyOf, i6, i6 + 1, i7);
            }
            objArrCopyOf[i8] = null;
            return new d(objArr, objArrCopyOf, (i4 + i7) - 1, i5);
        }
        if (i5 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                p3.g.d(objArr, "copyOf(...)");
            }
            return new h(objArr);
        }
        e1.a aVar = new e1.a(null);
        Object[] objArrK = k(objArr, i5, i4 - 1, aVar);
        p3.g.b(objArrK);
        Object obj = aVar.f1112a;
        p3.g.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (objArrK[1] != null) {
            return new d(objArrK, objArr3, i4, i5);
        }
        Object obj2 = objArrK[0];
        p3.g.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new d((Object[]) obj2, objArr3, i4, i5 - 5);
    }

    public final int p() {
        return (this.f3827f - 1) & (-32);
    }
}
