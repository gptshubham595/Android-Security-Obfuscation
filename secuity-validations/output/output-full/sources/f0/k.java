package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public int f1186a;

    /* renamed from: b, reason: collision with root package name */
    public int f1187b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1188c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1189d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1190e;

    public int a(long j4) {
        int i4 = this.f1186a + 1;
        long[] jArr = (long[]) this.f1188c;
        int length = jArr.length;
        if (i4 > length) {
            int i5 = length * 2;
            long[] jArr2 = new long[i5];
            int[] iArr = new int[i5];
            e3.l.O(jArr, jArr2, 0, 0, jArr.length);
            e3.l.Q((int[]) this.f1189d, iArr, 0, 0, 14);
            this.f1188c = jArr2;
            this.f1189d = iArr;
        }
        int i6 = this.f1186a;
        this.f1186a = i6 + 1;
        int length2 = ((int[]) this.f1190e).length;
        if (this.f1187b >= length2) {
            int i7 = length2 * 2;
            int[] iArr2 = new int[i7];
            int i8 = 0;
            while (i8 < i7) {
                int i9 = i8 + 1;
                iArr2[i8] = i9;
                i8 = i9;
            }
            e3.l.Q((int[]) this.f1190e, iArr2, 0, 0, 14);
            this.f1190e = iArr2;
        }
        int i10 = this.f1187b;
        int[] iArr3 = (int[]) this.f1190e;
        this.f1187b = iArr3[i10];
        long[] jArr3 = (long[]) this.f1188c;
        jArr3[i6] = j4;
        ((int[]) this.f1189d)[i6] = i10;
        iArr3[i10] = i6;
        while (i6 > 0) {
            int i11 = ((i6 + 1) >> 1) - 1;
            if (p3.g.g(jArr3[i11], j4) <= 0) {
                break;
            }
            c(i11, i6);
            i6 = i11;
        }
        return i10;
    }

    public void b(int i4) {
        int i5 = this.f1187b;
        boolean z4 = false;
        if (i4 >= 0 && i4 < i5) {
            z4 = true;
        }
        if (z4) {
            return;
        }
        q1.a.a("lineIndex(" + i4 + ") is out of bounds [0, " + i5 + ')');
    }

    public void c(int i4, int i5) {
        long[] jArr = (long[]) this.f1188c;
        int[] iArr = (int[]) this.f1189d;
        int[] iArr2 = (int[]) this.f1190e;
        long j4 = jArr[i4];
        jArr[i4] = jArr[i5];
        jArr[i5] = j4;
        int i6 = iArr[i4];
        int i7 = iArr[i5];
        iArr[i4] = i7;
        iArr[i5] = i6;
        iArr2[i7] = i4;
        iArr2[i6] = i5;
    }
}
