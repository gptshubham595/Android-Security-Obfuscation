package i;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class c1 {

    /* renamed from: m, reason: collision with root package name */
    private int[] f2533m;

    /* renamed from: n, reason: collision with root package name */
    private Object[] f2534n;

    /* renamed from: o, reason: collision with root package name */
    private int f2535o;

    public c1() {
        this(0, 1, null);
    }

    private final int d(Object obj, int i5) {
        int i6 = this.f2535o;
        if (i6 == 0) {
            return -1;
        }
        int iA = j.a.a(this.f2533m, i6, i5);
        if (iA < 0 || v3.n.a(obj, this.f2534n[iA << 1])) {
            return iA;
        }
        int i7 = iA + 1;
        while (i7 < i6 && this.f2533m[i7] == i5) {
            if (v3.n.a(obj, this.f2534n[i7 << 1])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = iA - 1; i8 >= 0 && this.f2533m[i8] == i5; i8--) {
            if (v3.n.a(obj, this.f2534n[i8 << 1])) {
                return i8;
            }
        }
        return ~i7;
    }

    private final int f() {
        int i5 = this.f2535o;
        if (i5 == 0) {
            return -1;
        }
        int iA = j.a.a(this.f2533m, i5, 0);
        if (iA < 0 || this.f2534n[iA << 1] == null) {
            return iA;
        }
        int i6 = iA + 1;
        while (i6 < i5 && this.f2533m[i6] == 0) {
            if (this.f2534n[i6 << 1] == null) {
                return i6;
            }
            i6++;
        }
        for (int i7 = iA - 1; i7 >= 0 && this.f2533m[i7] == 0; i7--) {
            if (this.f2534n[i7 << 1] == null) {
                return i7;
            }
        }
        return ~i6;
    }

    public final int b(Object obj) {
        int i5 = this.f2535o * 2;
        Object[] objArr = this.f2534n;
        if (obj == null) {
            for (int i6 = 1; i6 < i5; i6 += 2) {
                if (objArr[i6] == null) {
                    return i6 >> 1;
                }
            }
            return -1;
        }
        for (int i7 = 1; i7 < i5; i7 += 2) {
            if (v3.n.a(obj, objArr[i7])) {
                return i7 >> 1;
            }
        }
        return -1;
    }

    public void c(int i5) {
        int i6 = this.f2535o;
        int[] iArr = this.f2533m;
        if (iArr.length < i5) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i5);
            v3.n.d(iArrCopyOf, "copyOf(...)");
            this.f2533m = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f2534n, i5 * 2);
            v3.n.d(objArrCopyOf, "copyOf(...)");
            this.f2534n = objArrCopyOf;
        }
        if (this.f2535o != i6) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.f2535o > 0) {
            this.f2533m = j.a.f2833a;
            this.f2534n = j.a.f2835c;
            this.f2535o = 0;
        }
        if (this.f2535o > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return b(obj) >= 0;
    }

    public int e(Object obj) {
        return obj == null ? f() : d(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof c1) {
                if (size() != ((c1) obj).size()) {
                    return false;
                }
                c1 c1Var = (c1) obj;
                int i5 = this.f2535o;
                for (int i6 = 0; i6 < i5; i6++) {
                    Object objH = h(i6);
                    Object objK = k(i6);
                    Object obj2 = c1Var.get(objH);
                    if (objK == null) {
                        if (obj2 != null || !c1Var.containsKey(objH)) {
                            return false;
                        }
                    } else if (!v3.n.a(objK, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i7 = this.f2535o;
            for (int i8 = 0; i8 < i7; i8++) {
                Object objH2 = h(i8);
                Object objK2 = k(i8);
                Object obj3 = ((Map) obj).get(objH2);
                if (objK2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objH2)) {
                        return false;
                    }
                } else if (!v3.n.a(objK2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public Object get(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return this.f2534n[(iE << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iE = e(obj);
        return iE >= 0 ? this.f2534n[(iE << 1) + 1] : obj2;
    }

    public Object h(int i5) {
        boolean z4 = false;
        if (i5 >= 0 && i5 < this.f2535o) {
            z4 = true;
        }
        if (!z4) {
            j.d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        return this.f2534n[i5 << 1];
    }

    public int hashCode() {
        int[] iArr = this.f2533m;
        Object[] objArr = this.f2534n;
        int i5 = this.f2535o;
        int i6 = 1;
        int i7 = 0;
        int iHashCode = 0;
        while (i7 < i5) {
            Object obj = objArr[i6];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i7];
            i7++;
            i6 += 2;
        }
        return iHashCode;
    }

    public Object i(int i5) {
        if (!(i5 >= 0 && i5 < this.f2535o)) {
            j.d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        Object[] objArr = this.f2534n;
        int i6 = i5 << 1;
        Object obj = objArr[i6 + 1];
        int i7 = this.f2535o;
        if (i7 <= 1) {
            clear();
            return obj;
        }
        int i8 = i7 - 1;
        int[] iArr = this.f2533m;
        if (iArr.length <= 8 || i7 >= iArr.length / 3) {
            if (i5 < i8) {
                int i9 = i5 + 1;
                j3.k.e(iArr, iArr, i5, i9, i7);
                Object[] objArr2 = this.f2534n;
                j3.k.g(objArr2, objArr2, i6, i9 << 1, i7 << 1);
            }
            Object[] objArr3 = this.f2534n;
            int i10 = i8 << 1;
            objArr3[i10] = null;
            objArr3[i10 + 1] = null;
        } else {
            int i11 = i7 > 8 ? i7 + (i7 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            v3.n.d(iArrCopyOf, "copyOf(...)");
            this.f2533m = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f2534n, i11 << 1);
            v3.n.d(objArrCopyOf, "copyOf(...)");
            this.f2534n = objArrCopyOf;
            if (i7 != this.f2535o) {
                throw new ConcurrentModificationException();
            }
            if (i5 > 0) {
                j3.k.e(iArr, this.f2533m, 0, 0, i5);
                j3.k.g(objArr, this.f2534n, 0, 0, i6);
            }
            if (i5 < i8) {
                int i12 = i5 + 1;
                j3.k.e(iArr, this.f2533m, i5, i12, i7);
                j3.k.g(objArr, this.f2534n, i6, i12 << 1, i7 << 1);
            }
        }
        if (i7 != this.f2535o) {
            throw new ConcurrentModificationException();
        }
        this.f2535o = i8;
        return obj;
    }

    public boolean isEmpty() {
        return this.f2535o <= 0;
    }

    public Object j(int i5, Object obj) {
        boolean z4 = false;
        if (i5 >= 0 && i5 < this.f2535o) {
            z4 = true;
        }
        if (!z4) {
            j.d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        int i6 = (i5 << 1) + 1;
        Object[] objArr = this.f2534n;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public Object k(int i5) {
        boolean z4 = false;
        if (i5 >= 0 && i5 < this.f2535o) {
            z4 = true;
        }
        if (!z4) {
            j.d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        return this.f2534n[(i5 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i5 = this.f2535o;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iD = obj != null ? d(obj, iHashCode) : f();
        if (iD >= 0) {
            int i6 = (iD << 1) + 1;
            Object[] objArr = this.f2534n;
            Object obj3 = objArr[i6];
            objArr[i6] = obj2;
            return obj3;
        }
        int i7 = ~iD;
        int[] iArr = this.f2533m;
        if (i5 >= iArr.length) {
            int i8 = 8;
            if (i5 >= 8) {
                i8 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i8 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i8);
            v3.n.d(iArrCopyOf, "copyOf(...)");
            this.f2533m = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f2534n, i8 << 1);
            v3.n.d(objArrCopyOf, "copyOf(...)");
            this.f2534n = objArrCopyOf;
            if (i5 != this.f2535o) {
                throw new ConcurrentModificationException();
            }
        }
        if (i7 < i5) {
            int[] iArr2 = this.f2533m;
            int i9 = i7 + 1;
            j3.k.e(iArr2, iArr2, i9, i7, i5);
            Object[] objArr2 = this.f2534n;
            j3.k.g(objArr2, objArr2, i9 << 1, i7 << 1, this.f2535o << 1);
        }
        int i10 = this.f2535o;
        if (i5 == i10) {
            int[] iArr3 = this.f2533m;
            if (i7 < iArr3.length) {
                iArr3[i7] = iHashCode;
                Object[] objArr3 = this.f2534n;
                int i11 = i7 << 1;
                objArr3[i11] = obj;
                objArr3[i11 + 1] = obj2;
                this.f2535o = i10 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return i(iE);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE >= 0) {
            return j(iE, obj2);
        }
        return null;
    }

    public int size() {
        return this.f2535o;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2535o * 28);
        sb.append('{');
        int i5 = this.f2535o;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object objH = h(i6);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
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

    public c1(int i5) {
        this.f2533m = i5 == 0 ? j.a.f2833a : new int[i5];
        this.f2534n = i5 == 0 ? j.a.f2835c : new Object[i5 << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0 || !v3.n.a(obj2, k(iE))) {
            return false;
        }
        i(iE);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iE = e(obj);
        if (iE < 0 || !v3.n.a(obj2, k(iE))) {
            return false;
        }
        j(iE, obj3);
        return true;
    }

    public /* synthetic */ c1(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 0 : i5);
    }
}
