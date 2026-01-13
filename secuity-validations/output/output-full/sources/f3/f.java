package f3;

import a0.i;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f implements Map, Serializable, q3.c {

    /* renamed from: q, reason: collision with root package name */
    public static final f f1283q;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f1284d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f1285e;

    /* renamed from: f, reason: collision with root package name */
    public int[] f1286f;

    /* renamed from: g, reason: collision with root package name */
    public int[] f1287g;

    /* renamed from: h, reason: collision with root package name */
    public int f1288h;

    /* renamed from: i, reason: collision with root package name */
    public int f1289i;

    /* renamed from: j, reason: collision with root package name */
    public int f1290j;

    /* renamed from: k, reason: collision with root package name */
    public int f1291k;

    /* renamed from: l, reason: collision with root package name */
    public int f1292l;

    /* renamed from: m, reason: collision with root package name */
    public g f1293m;

    /* renamed from: n, reason: collision with root package name */
    public i f1294n;

    /* renamed from: o, reason: collision with root package name */
    public g f1295o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1296p;

    static {
        f fVar = new f(0);
        fVar.f1296p = true;
        f1283q = fVar;
    }

    public f(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i4];
        int[] iArr = new int[i4];
        int iHighestOneBit = Integer.highestOneBit((i4 < 1 ? 1 : i4) * 3);
        this.f1284d = objArr;
        this.f1285e = null;
        this.f1286f = iArr;
        this.f1287g = new int[iHighestOneBit];
        this.f1288h = 2;
        this.f1289i = 0;
        this.f1290j = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int a(Object obj) {
        b();
        while (true) {
            int i4 = i(obj);
            int i5 = this.f1288h * 2;
            int length = this.f1287g.length / 2;
            if (i5 > length) {
                i5 = length;
            }
            int i6 = 0;
            while (true) {
                int[] iArr = this.f1287g;
                int i7 = iArr[i4];
                if (i7 <= 0) {
                    int i8 = this.f1289i;
                    Object[] objArr = this.f1284d;
                    if (i8 < objArr.length) {
                        int i9 = i8 + 1;
                        this.f1289i = i9;
                        objArr[i8] = obj;
                        this.f1286f[i8] = i4;
                        iArr[i4] = i9;
                        this.f1292l++;
                        this.f1291k++;
                        if (i6 > this.f1288h) {
                            this.f1288h = i6;
                        }
                        return i8;
                    }
                    f(1);
                } else {
                    if (p3.g.a(this.f1284d[i7 - 1], obj)) {
                        return -i7;
                    }
                    i6++;
                    if (i6 > i5) {
                        j(this.f1287g.length * 2);
                        break;
                    }
                    i4 = i4 == 0 ? this.f1287g.length - 1 : i4 - 1;
                }
            }
        }
    }

    public final void b() {
        if (this.f1296p) {
            throw new UnsupportedOperationException();
        }
    }

    public final void c(boolean z4) {
        int i4;
        Object[] objArr = this.f1285e;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i4 = this.f1289i;
            if (i5 >= i4) {
                break;
            }
            int[] iArr = this.f1286f;
            int i7 = iArr[i5];
            if (i7 >= 0) {
                Object[] objArr2 = this.f1284d;
                objArr2[i6] = objArr2[i5];
                if (objArr != null) {
                    objArr[i6] = objArr[i5];
                }
                if (z4) {
                    iArr[i6] = i7;
                    this.f1287g[i7] = i6 + 1;
                }
                i6++;
            }
            i5++;
        }
        r3.a.I(this.f1284d, i6, i4);
        if (objArr != null) {
            r3.a.I(objArr, i6, this.f1289i);
        }
        this.f1289i = i6;
    }

    @Override // java.util.Map
    public final void clear() {
        b();
        int i4 = this.f1289i - 1;
        if (i4 >= 0) {
            int i5 = 0;
            while (true) {
                int[] iArr = this.f1286f;
                int i6 = iArr[i5];
                if (i6 >= 0) {
                    this.f1287g[i6] = 0;
                    iArr[i5] = -1;
                }
                if (i5 == i4) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        r3.a.I(this.f1284d, 0, this.f1289i);
        Object[] objArr = this.f1285e;
        if (objArr != null) {
            r3.a.I(objArr, 0, this.f1289i);
        }
        this.f1292l = 0;
        this.f1289i = 0;
        this.f1291k++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final boolean d(Collection collection) {
        p3.g.e(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!e((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean e(Map.Entry entry) {
        p3.g.e(entry, "entry");
        int iG = g(entry.getKey());
        if (iG < 0) {
            return false;
        }
        Object[] objArr = this.f1285e;
        p3.g.b(objArr);
        return p3.g.a(objArr[iG], entry.getValue());
    }

    @Override // java.util.Map
    public final Set entrySet() {
        g gVar = this.f1295o;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this, 0);
        this.f1295o = gVar2;
        return gVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f1292l == map.size() && d(map.entrySet());
    }

    public final void f(int i4) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f1284d;
        int length = objArr.length;
        int i5 = this.f1289i;
        int i6 = length - i5;
        int i7 = i5 - this.f1292l;
        if (i6 < i4 && i6 + i7 >= i4 && i7 >= objArr.length / 4) {
            c(true);
            return;
        }
        int i8 = i5 + i4;
        if (i8 < 0) {
            throw new OutOfMemoryError();
        }
        if (i8 > objArr.length) {
            int length2 = objArr.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - i8 < 0) {
                i9 = i8;
            }
            if (i9 - 2147483639 > 0) {
                i9 = i8 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i9);
            p3.g.d(objArrCopyOf2, "copyOf(...)");
            this.f1284d = objArrCopyOf2;
            Object[] objArr2 = this.f1285e;
            if (objArr2 != null) {
                objArrCopyOf = Arrays.copyOf(objArr2, i9);
                p3.g.d(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.f1285e = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.f1286f, i9);
            p3.g.d(iArrCopyOf, "copyOf(...)");
            this.f1286f = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i9 >= 1 ? i9 : 1) * 3);
            if (iHighestOneBit > this.f1287g.length) {
                j(iHighestOneBit);
            }
        }
    }

    public final int g(Object obj) {
        int i4 = i(obj);
        int i5 = this.f1288h;
        while (true) {
            int i6 = this.f1287g[i4];
            if (i6 == 0) {
                return -1;
            }
            if (i6 > 0) {
                int i7 = i6 - 1;
                if (p3.g.a(this.f1284d[i7], obj)) {
                    return i7;
                }
            }
            i5--;
            if (i5 < 0) {
                return -1;
            }
            i4 = i4 == 0 ? this.f1287g.length - 1 : i4 - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.f1285e;
        p3.g.b(objArr);
        return objArr[iG];
    }

    public final int h(Object obj) {
        int i4 = this.f1289i;
        while (true) {
            i4--;
            if (i4 < 0) {
                return -1;
            }
            if (this.f1286f[i4] >= 0) {
                Object[] objArr = this.f1285e;
                p3.g.b(objArr);
                if (p3.g.a(objArr[i4], obj)) {
                    return i4;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        c cVar = new c(this, 0);
        int i4 = 0;
        while (cVar.hasNext()) {
            int i5 = cVar.f1279d;
            f fVar = (f) cVar.f1282g;
            if (i5 >= fVar.f1289i) {
                throw new NoSuchElementException();
            }
            cVar.f1279d = i5 + 1;
            cVar.f1280e = i5;
            Object obj = fVar.f1284d[i5];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = fVar.f1285e;
            p3.g.b(objArr);
            Object obj2 = objArr[cVar.f1280e];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            cVar.c();
            i4 += iHashCode ^ iHashCode2;
        }
        return i4;
    }

    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f1290j;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f1292l == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f1286f[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(int r6) {
        /*
            r5 = this;
            int r0 = r5.f1291k
            int r0 = r0 + 1
            r5.f1291k = r0
            int r0 = r5.f1289i
            int r1 = r5.f1292l
            r2 = 0
            if (r0 <= r1) goto L10
            r5.c(r2)
        L10:
            int[] r0 = new int[r6]
            r5.f1287g = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.f1290j = r6
        L1c:
            int r6 = r5.f1289i
            if (r2 >= r6) goto L50
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.f1284d
            r0 = r0[r2]
            int r0 = r5.i(r0)
            int r1 = r5.f1288h
        L2c:
            int[] r3 = r5.f1287g
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.f1286f
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r6.<init>(r0)
            throw r6
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f3.f.j(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[LOOP:0: B:9:0x0024->B:33:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f1284d
            java.lang.String r1 = "<this>"
            p3.g.e(r0, r1)
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.f1285e
            if (r0 == 0) goto L10
            r0[r12] = r1
        L10:
            int[] r0 = r11.f1286f
            r0 = r0[r12]
            int r1 = r11.f1288h
            int r1 = r1 * 2
            int[] r2 = r11.f1287g
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L20
            r1 = r2
        L20:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L24:
            int r5 = r0 + (-1)
            if (r0 != 0) goto L2e
            int[] r0 = r11.f1287g
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L2f
        L2e:
            r0 = r5
        L2f:
            int r4 = r4 + 1
            int r5 = r11.f1288h
            r6 = -1
            if (r4 <= r5) goto L3b
            int[] r0 = r11.f1287g
            r0[r1] = r2
            goto L6c
        L3b:
            int[] r5 = r11.f1287g
            r7 = r5[r0]
            if (r7 != 0) goto L44
            r5[r1] = r2
            goto L6c
        L44:
            if (r7 >= 0) goto L4b
            r5[r1] = r6
        L48:
            r1 = r0
            r4 = r2
            goto L65
        L4b:
            java.lang.Object[] r5 = r11.f1284d
            int r8 = r7 + (-1)
            r5 = r5[r8]
            int r5 = r11.i(r5)
            int r5 = r5 - r0
            int[] r9 = r11.f1287g
            int r10 = r9.length
            int r10 = r10 + (-1)
            r5 = r5 & r10
            if (r5 < r4) goto L65
            r9[r1] = r7
            int[] r4 = r11.f1286f
            r4[r8] = r1
            goto L48
        L65:
            int r3 = r3 + r6
            if (r3 >= 0) goto L24
            int[] r0 = r11.f1287g
            r0[r1] = r6
        L6c:
            int[] r0 = r11.f1286f
            r0[r12] = r6
            int r12 = r11.f1292l
            int r12 = r12 + r6
            r11.f1292l = r12
            int r12 = r11.f1291k
            int r12 = r12 + 1
            r11.f1291k = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f3.f.k(int):void");
    }

    @Override // java.util.Map
    public final Set keySet() {
        g gVar = this.f1293m;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this, 1);
        this.f1293m = gVar2;
        return gVar2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        b();
        int iA = a(obj);
        Object[] objArr = this.f1285e;
        if (objArr == null) {
            int length = this.f1284d.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f1285e = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i4 = (-iA) - 1;
        Object obj3 = objArr[i4];
        objArr[i4] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        p3.g.e(map, "from");
        b();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.f1285e;
            if (objArr == null) {
                int length = this.f1284d.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f1285e = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i4 = (-iA) - 1;
                if (!p3.g.a(entry.getValue(), objArr[i4])) {
                    objArr[i4] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        b();
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.f1285e;
        p3.g.b(objArr);
        Object obj2 = objArr[iG];
        k(iG);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f1292l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f1292l * 3) + 2);
        sb.append("{");
        int i4 = 0;
        c cVar = new c(this, 0);
        while (cVar.hasNext()) {
            if (i4 > 0) {
                sb.append(", ");
            }
            int i5 = cVar.f1279d;
            f fVar = (f) cVar.f1282g;
            if (i5 >= fVar.f1289i) {
                throw new NoSuchElementException();
            }
            cVar.f1279d = i5 + 1;
            cVar.f1280e = i5;
            Object obj = fVar.f1284d[i5];
            if (obj == fVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = fVar.f1285e;
            p3.g.b(objArr);
            Object obj2 = objArr[cVar.f1280e];
            if (obj2 == fVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            cVar.c();
            i4++;
        }
        sb.append("}");
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        i iVar = this.f1294n;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(1, this);
        this.f1294n = iVar2;
        return iVar2;
    }
}
