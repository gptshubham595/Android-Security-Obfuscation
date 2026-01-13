package f0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    private int f2049a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f2050b = new int[16];

    /* renamed from: c, reason: collision with root package name */
    private d0.w[] f2051c = new d0.w[16];

    private final int b(Object obj, int i5) {
        int i6 = this.f2049a - 1;
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) >>> 1;
            int i9 = this.f2050b[i8];
            if (i9 < i5) {
                i7 = i8 + 1;
            } else {
                if (i9 <= i5) {
                    d0.w wVar = this.f2051c[i8];
                    return obj == (wVar != null ? wVar.get() : null) ? i8 : c(i8, obj, i5);
                }
                i6 = i8 - 1;
            }
        }
        return -(i7 + 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001d, code lost:
    
        r4 = r4 + 1;
        r0 = r3.f2049a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0021, code lost:
    
        if (r4 >= r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        if (r3.f2050b[r4] == r6) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
    
        return -(r4 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
    
        r2 = r3.f2051c[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
    
        if (r2 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        r2 = r2.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        if (r2 != r5) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003b, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003c, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
    
        r4 = r3.f2049a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int c(int r4, java.lang.Object r5, int r6) {
        /*
            r3 = this;
            int r0 = r4 + (-1)
        L2:
            r1 = 0
            r2 = -1
            if (r2 >= r0) goto L1d
            int[] r2 = r3.f2050b
            r2 = r2[r0]
            if (r2 == r6) goto Ld
            goto L1d
        Ld:
            d0.w[] r2 = r3.f2051c
            r2 = r2[r0]
            if (r2 == 0) goto L17
            java.lang.Object r1 = r2.get()
        L17:
            if (r1 != r5) goto L1a
            return r0
        L1a:
            int r0 = r0 + (-1)
            goto L2
        L1d:
            int r4 = r4 + 1
            int r0 = r3.f2049a
        L21:
            if (r4 >= r0) goto L3f
            int[] r2 = r3.f2050b
            r2 = r2[r4]
            if (r2 == r6) goto L2d
        L29:
            int r4 = r4 + 1
            int r4 = -r4
            return r4
        L2d:
            d0.w[] r2 = r3.f2051c
            r2 = r2[r4]
            if (r2 == 0) goto L38
            java.lang.Object r2 = r2.get()
            goto L39
        L38:
            r2 = r1
        L39:
            if (r2 != r5) goto L3c
            return r4
        L3c:
            int r4 = r4 + 1
            goto L21
        L3f:
            int r4 = r3.f2049a
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.h0.c(int, java.lang.Object, int):int");
    }

    public final boolean a(Object obj) {
        int iB;
        int i5 = this.f2049a;
        int iA = d0.q.a(obj);
        if (i5 > 0) {
            iB = b(obj, iA);
            if (iB >= 0) {
                return false;
            }
        } else {
            iB = -1;
        }
        int i6 = -(iB + 1);
        d0.w[] wVarArr = this.f2051c;
        int length = wVarArr.length;
        if (i5 == length) {
            int i7 = length * 2;
            d0.w[] wVarArr2 = new d0.w[i7];
            int[] iArr = new int[i7];
            int i8 = i6 + 1;
            System.arraycopy(wVarArr, i6, wVarArr2, i8, i5 - i6);
            System.arraycopy(this.f2051c, 0, wVarArr2, 0, i6);
            j3.k.e(this.f2050b, iArr, i8, i6, i5);
            j3.k.i(this.f2050b, iArr, 0, 0, i6, 6, null);
            this.f2051c = wVarArr2;
            this.f2050b = iArr;
        } else {
            int i9 = i6 + 1;
            System.arraycopy(wVarArr, i6, wVarArr, i9, i5 - i6);
            int[] iArr2 = this.f2050b;
            j3.k.e(iArr2, iArr2, i9, i6, i5);
        }
        this.f2051c[i6] = new d0.w(obj);
        this.f2050b[i6] = iA;
        this.f2049a++;
        return true;
    }

    public final int[] d() {
        return this.f2050b;
    }

    public final int e() {
        return this.f2049a;
    }

    public final d0.w[] f() {
        return this.f2051c;
    }

    public final void g(int i5) {
        this.f2049a = i5;
    }
}
