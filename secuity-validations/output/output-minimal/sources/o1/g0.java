package o1;

import android.text.Layout;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final Layout f3885a;

    /* renamed from: b, reason: collision with root package name */
    private final List f3886b;

    /* renamed from: c, reason: collision with root package name */
    private final List f3887c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean[] f3888d;

    /* renamed from: e, reason: collision with root package name */
    private char[] f3889e;

    /* renamed from: f, reason: collision with root package name */
    private final int f3890f;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f3891a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3892b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f3893c;

        public a(int i5, int i6, boolean z4) {
            this.f3891a = i5;
            this.f3892b = i6;
            this.f3893c = z4;
        }

        public final int a() {
            return this.f3892b;
        }

        public final int b() {
            return this.f3891a;
        }

        public final boolean c() {
            return this.f3893c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3891a == aVar.f3891a && this.f3892b == aVar.f3892b && this.f3893c == aVar.f3893c;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f3891a) * 31) + Integer.hashCode(this.f3892b)) * 31) + Boolean.hashCode(this.f3893c);
        }

        public String toString() {
            return "BidiRun(start=" + this.f3891a + ", end=" + this.f3892b + ", isRtl=" + this.f3893c + ')';
        }
    }

    public g0(Layout layout) {
        this.f3885a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iF = b4.e.F(this.f3885a.getText(), '\n', length, false, 4, null);
            length = iF < 0 ? this.f3885a.getText().length() : iF + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.f3885a.getText().length());
        this.f3886b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i5 = 0; i5 < size; i5++) {
            arrayList2.add(null);
        }
        this.f3887c = arrayList2;
        this.f3888d = new boolean[this.f3886b.size()];
        this.f3890f = this.f3886b.size();
    }

    private final float b(int i5, boolean z4) {
        int iH = y3.g.h(i5, this.f3885a.getLineEnd(this.f3885a.getLineForOffset(i5)));
        return z4 ? this.f3885a.getPrimaryHorizontal(iH) : this.f3885a.getSecondaryHorizontal(iH);
    }

    private final int i(int i5, int i6) {
        while (i5 > i6 && g(this.f3885a.getText().charAt(i5 - 1))) {
            i5--;
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.text.Bidi a(int r11) {
        /*
            r10 = this;
            boolean[] r0 = r10.f3888d
            boolean r0 = r0[r11]
            if (r0 == 0) goto Lf
            java.util.List r0 = r10.f3887c
            java.lang.Object r11 = r0.get(r11)
            java.text.Bidi r11 = (java.text.Bidi) r11
            return r11
        Lf:
            r0 = 0
            if (r11 != 0) goto L14
            r1 = r0
            goto L22
        L14:
            java.util.List r1 = r10.f3886b
            int r2 = r11 + (-1)
            java.lang.Object r1 = r1.get(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
        L22:
            java.util.List r2 = r10.f3886b
            java.lang.Object r2 = r2.get(r11)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r8 = r2 - r1
            char[] r3 = r10.f3889e
            if (r3 == 0) goto L3a
            int r4 = r3.length
            if (r4 >= r8) goto L38
            goto L3a
        L38:
            r4 = r3
            goto L3d
        L3a:
            char[] r3 = new char[r8]
            goto L38
        L3d:
            android.text.Layout r3 = r10.f3885a
            java.lang.CharSequence r3 = r3.getText()
            android.text.TextUtils.getChars(r3, r1, r2, r4, r0)
            boolean r0 = java.text.Bidi.requiresBidi(r4, r0, r8)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L60
            boolean r9 = r10.h(r11)
            java.text.Bidi r3 = new java.text.Bidi
            r6 = 0
            r7 = 0
            r5 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            int r0 = r3.getRunCount()
            if (r0 != r2) goto L61
        L60:
            r3 = r1
        L61:
            java.util.List r0 = r10.f3887c
            r0.set(r11, r3)
            boolean[] r0 = r10.f3888d
            r0[r11] = r2
            if (r3 == 0) goto L73
            char[] r11 = r10.f3889e
            if (r4 != r11) goto L72
            r4 = r1
            goto L73
        L72:
            r4 = r11
        L73:
            r10.f3889e = r4
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.g0.a(int):java.text.Bidi");
    }

    public final float c(int i5, boolean z4, boolean z5) {
        int i6 = i5;
        if (!z5) {
            return b(i5, z4);
        }
        int iA = f0.a(this.f3885a, i6, z5);
        int lineStart = this.f3885a.getLineStart(iA);
        int lineEnd = this.f3885a.getLineEnd(iA);
        if (i6 != lineStart && i6 != lineEnd) {
            return b(i5, z4);
        }
        if (i6 == 0 || i6 == this.f3885a.getText().length()) {
            return b(i5, z4);
        }
        int iE = e(i6, z5);
        boolean zH = h(iE);
        int i7 = i(lineEnd, lineStart);
        int iF = f(iE);
        int i8 = lineStart - iF;
        int i9 = i7 - iF;
        Bidi bidiA = a(iE);
        Bidi bidiCreateLineBidi = bidiA != null ? bidiA.createLineBidi(i8, i9) : null;
        boolean z6 = false;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = this.f3885a.isRtlCharAt(lineStart);
            if (z4 || zH == zIsRtlCharAt) {
                zH = !zH;
            }
            if (i6 == lineStart) {
                z6 = zH;
            } else if (!zH) {
                z6 = true;
            }
            Layout layout = this.f3885a;
            return z6 ? layout.getLineLeft(iA) : layout.getLineRight(iA);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        a[] aVarArr = new a[runCount];
        for (int i10 = 0; i10 < runCount; i10++) {
            aVarArr[i10] = new a(bidiCreateLineBidi.getRunStart(i10) + lineStart, bidiCreateLineBidi.getRunLimit(i10) + lineStart, bidiCreateLineBidi.getRunLevel(i10) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i11 = 0; i11 < runCount2; i11++) {
            bArr[i11] = (byte) bidiCreateLineBidi.getRunLevel(i11);
        }
        Bidi.reorderVisually(bArr, 0, aVarArr, 0, runCount);
        int i12 = -1;
        if (i6 == lineStart) {
            int i13 = 0;
            while (true) {
                if (i13 >= runCount) {
                    break;
                }
                if (aVarArr[i13].b() == i6) {
                    i12 = i13;
                    break;
                }
                i13++;
            }
            a aVar = aVarArr[i12];
            if (z4 || zH == aVar.c()) {
                zH = !zH;
            }
            return (i12 == 0 && zH) ? this.f3885a.getLineLeft(iA) : (i12 != j3.k.B(aVarArr) || zH) ? zH ? this.f3885a.getPrimaryHorizontal(aVarArr[i12 - 1].b()) : this.f3885a.getPrimaryHorizontal(aVarArr[i12 + 1].b()) : this.f3885a.getLineRight(iA);
        }
        if (i6 > i7) {
            i6 = i(i6, lineStart);
        }
        int i14 = 0;
        while (true) {
            if (i14 >= runCount) {
                break;
            }
            if (aVarArr[i14].a() == i6) {
                i12 = i14;
                break;
            }
            i14++;
        }
        a aVar2 = aVarArr[i12];
        if (!z4 && zH != aVar2.c()) {
            zH = !zH;
        }
        return (i12 == 0 && zH) ? this.f3885a.getLineLeft(iA) : (i12 != j3.k.B(aVarArr) || zH) ? zH ? this.f3885a.getPrimaryHorizontal(aVarArr[i12 - 1].a()) : this.f3885a.getPrimaryHorizontal(aVarArr[i12 + 1].a()) : this.f3885a.getLineRight(iA);
    }

    public final int d(int i5) {
        return i(this.f3885a.getLineEnd(i5), this.f3885a.getLineStart(i5));
    }

    public final int e(int i5, boolean z4) {
        int iJ = j3.q.j(this.f3886b, Integer.valueOf(i5), 0, 0, 6, null);
        int i6 = iJ < 0 ? -(iJ + 1) : iJ + 1;
        if (z4 && i6 > 0) {
            int i7 = i6 - 1;
            if (i5 == ((Number) this.f3886b.get(i7)).intValue()) {
                return i7;
            }
        }
        return i6;
    }

    public final int f(int i5) {
        if (i5 == 0) {
            return 0;
        }
        return ((Number) this.f3886b.get(i5 - 1)).intValue();
    }

    public final boolean g(char c5) {
        if (c5 == ' ' || c5 == '\n' || c5 == 5760) {
            return true;
        }
        return (v3.n.f(c5, 8192) >= 0 && v3.n.f(c5, 8202) <= 0 && c5 != 8199) || c5 == 8287 || c5 == 12288;
    }

    public final boolean h(int i5) {
        return this.f3885a.getParagraphDirection(this.f3885a.getLineForOffset(f(i5))) == -1;
    }
}
