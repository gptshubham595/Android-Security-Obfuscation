package i;

import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class v implements Cloneable {

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ boolean f2668m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ long[] f2669n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object[] f2670o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ int f2671p;

    public v(int i5) {
        if (i5 == 0) {
            this.f2669n = j.a.f2834b;
            this.f2670o = j.a.f2835c;
        } else {
            int iF = j.a.f(i5);
            this.f2669n = new long[iF];
            this.f2670o = new Object[iF];
        }
    }

    public void a() {
        int i5 = this.f2671p;
        Object[] objArr = this.f2670o;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = null;
        }
        this.f2671p = 0;
        this.f2668m = false;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        v3.n.c(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        v vVar = (v) objClone;
        vVar.f2669n = (long[]) this.f2669n.clone();
        vVar.f2670o = (Object[]) this.f2670o.clone();
        return vVar;
    }

    public boolean c(long j5) {
        return e(j5) >= 0;
    }

    public Object d(long j5) {
        int iB = j.a.b(this.f2669n, this.f2671p, j5);
        if (iB < 0 || this.f2670o[iB] == w.f2673a) {
            return null;
        }
        return this.f2670o[iB];
    }

    public int e(long j5) {
        if (this.f2668m) {
            int i5 = this.f2671p;
            long[] jArr = this.f2669n;
            Object[] objArr = this.f2670o;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj = objArr[i7];
                if (obj != w.f2673a) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f2668m = false;
            this.f2671p = i6;
        }
        return j.a.b(this.f2669n, this.f2671p, j5);
    }

    public boolean f() {
        return j() == 0;
    }

    public long g(int i5) {
        if (!(i5 >= 0 && i5 < this.f2671p)) {
            j.d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        if (this.f2668m) {
            int i6 = this.f2671p;
            long[] jArr = this.f2669n;
            Object[] objArr = this.f2670o;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                Object obj = objArr[i8];
                if (obj != w.f2673a) {
                    if (i8 != i7) {
                        jArr[i7] = jArr[i8];
                        objArr[i7] = obj;
                        objArr[i8] = null;
                    }
                    i7++;
                }
            }
            this.f2668m = false;
            this.f2671p = i7;
        }
        return this.f2669n[i5];
    }

    public void h(long j5, Object obj) {
        int iB = j.a.b(this.f2669n, this.f2671p, j5);
        if (iB >= 0) {
            this.f2670o[iB] = obj;
            return;
        }
        int i5 = ~iB;
        if (i5 < this.f2671p && this.f2670o[i5] == w.f2673a) {
            this.f2669n[i5] = j5;
            this.f2670o[i5] = obj;
            return;
        }
        if (this.f2668m) {
            int i6 = this.f2671p;
            long[] jArr = this.f2669n;
            if (i6 >= jArr.length) {
                Object[] objArr = this.f2670o;
                int i7 = 0;
                for (int i8 = 0; i8 < i6; i8++) {
                    Object obj2 = objArr[i8];
                    if (obj2 != w.f2673a) {
                        if (i8 != i7) {
                            jArr[i7] = jArr[i8];
                            objArr[i7] = obj2;
                            objArr[i8] = null;
                        }
                        i7++;
                    }
                }
                this.f2668m = false;
                this.f2671p = i7;
                i5 = ~j.a.b(this.f2669n, i7, j5);
            }
        }
        int i9 = this.f2671p;
        if (i9 >= this.f2669n.length) {
            int iF = j.a.f(i9 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f2669n, iF);
            v3.n.d(jArrCopyOf, "copyOf(...)");
            this.f2669n = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f2670o, iF);
            v3.n.d(objArrCopyOf, "copyOf(...)");
            this.f2670o = objArrCopyOf;
        }
        int i10 = this.f2671p;
        if (i10 - i5 != 0) {
            long[] jArr2 = this.f2669n;
            int i11 = i5 + 1;
            j3.k.f(jArr2, jArr2, i11, i5, i10);
            Object[] objArr2 = this.f2670o;
            j3.k.g(objArr2, objArr2, i11, i5, this.f2671p);
        }
        this.f2669n[i5] = j5;
        this.f2670o[i5] = obj;
        this.f2671p++;
    }

    public void i(long j5) {
        int iB = j.a.b(this.f2669n, this.f2671p, j5);
        if (iB < 0 || this.f2670o[iB] == w.f2673a) {
            return;
        }
        this.f2670o[iB] = w.f2673a;
        this.f2668m = true;
    }

    public int j() {
        if (this.f2668m) {
            int i5 = this.f2671p;
            long[] jArr = this.f2669n;
            Object[] objArr = this.f2670o;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj = objArr[i7];
                if (obj != w.f2673a) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f2668m = false;
            this.f2671p = i6;
        }
        return this.f2671p;
    }

    public Object k(int i5) {
        if (!(i5 >= 0 && i5 < this.f2671p)) {
            j.d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        if (this.f2668m) {
            int i6 = this.f2671p;
            long[] jArr = this.f2669n;
            Object[] objArr = this.f2670o;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                Object obj = objArr[i8];
                if (obj != w.f2673a) {
                    if (i8 != i7) {
                        jArr[i7] = jArr[i8];
                        objArr[i7] = obj;
                        objArr[i8] = null;
                    }
                    i7++;
                }
            }
            this.f2668m = false;
            this.f2671p = i7;
        }
        return this.f2670o[i5];
    }

    public String toString() {
        if (j() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2671p * 28);
        sb.append('{');
        int i5 = this.f2671p;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(g(i6));
            sb.append('=');
            Object objK = k(i6);
            if (objK != sb) {
                sb.append(objK);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        v3.n.d(string, "toString(...)");
        return string;
    }

    public /* synthetic */ v(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 10 : i5);
    }
}
