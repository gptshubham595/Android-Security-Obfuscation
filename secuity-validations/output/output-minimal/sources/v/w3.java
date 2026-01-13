package v;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class w3 {

    /* renamed from: a, reason: collision with root package name */
    private static final long[] f5539a = new long[0];

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int[] iArr, int i5) {
        int i6 = i5 * 5;
        return i6 >= iArr.length ? iArr.length : iArr[i6 + 4] + Integer.bitCount(iArr[i6 + 1] >> 29);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b n(ArrayList arrayList, int i5, int i6) {
        int iS = s(arrayList, i5, i6);
        if (iS >= 0) {
            return (b) arrayList.get(iS);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int[] iArr, int i5) {
        return iArr[(i5 * 5) + 3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(int[] iArr, int i5, int i6, boolean z4, boolean z5, boolean z6, int i7, int i8) {
        int i9 = i5 * 5;
        iArr[i9] = i6;
        iArr[i9 + 1] = ((z4 ? 1 : 0) << 30) | ((z5 ? 1 : 0) << 29) | ((z6 ? 1 : 0) << 28);
        iArr[i9 + 2] = i7;
        iArr[i9 + 3] = 0;
        iArr[i9 + 4] = i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(ArrayList arrayList, int i5, int i6) {
        int iS = s(arrayList, i5, i6);
        return iS >= 0 ? iS : -(iS + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(int[] iArr, int i5) {
        int i6 = i5 * 5;
        return iArr[i6 + 4] + Integer.bitCount(iArr[i6 + 1] >> 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(ArrayList arrayList, int i5, int i6) {
        int size = arrayList.size() - 1;
        int i7 = 0;
        while (i7 <= size) {
            int i8 = (i7 + size) >>> 1;
            int iA = ((b) arrayList.get(i8)).a();
            if (iA < 0) {
                iA += i6;
            }
            int iF = v3.n.f(iA, i5);
            if (iF < 0) {
                i7 = i8 + 1;
            } else {
                if (iF <= 0) {
                    return i8;
                }
                size = i8 - 1;
            }
        }
        return -(i7 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(int[] iArr, int i5) {
        int i6 = i5 * 5;
        return iArr[i6 + 4] + Integer.bitCount(iArr[i6 + 1] >> 28);
    }

    public static final void u() {
        throw new ConcurrentModificationException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(int[] iArr, int i5, boolean z4) {
        int i6 = (i5 * 5) + 1;
        iArr[i6] = ((z4 ? 1 : 0) << 26) | (iArr[i6] & (-67108865));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(int[] iArr, int i5, int i6) {
        iArr[(i5 * 5) + 3] = i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(int[] iArr, int i5, boolean z4) {
        int i6 = (i5 * 5) + 1;
        iArr[i6] = ((z4 ? 1 : 0) << 27) | (iArr[i6] & (-134217729));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(int[] iArr, int i5, int i6) {
        if (i6 >= 0) {
        }
        int i7 = (i5 * 5) + 1;
        iArr[i7] = i6 | (iArr[i7] & (-67108864));
    }
}
