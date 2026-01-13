package l0;

import b1.k0;
import java.util.Comparator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final n f1923a = new n();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, java.lang.Object[]] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        m mVar = (m) obj;
        m mVar2 = (m) obj2;
        int i4 = 0;
        if (d.r(mVar) && d.r(mVar2)) {
            k0 k0VarP = b1.l.p(mVar);
            k0 k0VarP2 = b1.l.p(mVar2);
            if (!p3.g.a(k0VarP, k0VarP2)) {
                k0[] k0VarArr = new k0[16];
                int i5 = 0;
                while (k0VarP != null) {
                    int i6 = i5 + 1;
                    if (k0VarArr.length < i6) {
                        int length = k0VarArr.length;
                        ?? r5 = new Object[Math.max(i6, length * 2)];
                        System.arraycopy(k0VarArr, 0, r5, 0, length);
                        k0VarArr = r5;
                    }
                    if (i5 != 0) {
                        System.arraycopy(k0VarArr, 0, k0VarArr, 0 + 1, i5 + 0);
                    }
                    k0VarArr[0] = k0VarP;
                    i5++;
                    k0VarP = k0VarP.r();
                }
                k0[] k0VarArr2 = new k0[16];
                int i7 = 0;
                while (k0VarP2 != null) {
                    int i8 = i7 + 1;
                    if (k0VarArr2.length < i8) {
                        int length2 = k0VarArr2.length;
                        ?? r52 = new Object[Math.max(i8, length2 * 2)];
                        System.arraycopy(k0VarArr2, 0, r52, 0, length2);
                        k0VarArr2 = r52;
                    }
                    if (i7 != 0) {
                        System.arraycopy(k0VarArr2, 0, k0VarArr2, 0 + 1, i7 + 0);
                    }
                    k0VarArr2[0] = k0VarP2;
                    i7++;
                    k0VarP2 = k0VarP2.r();
                }
                int iMin = Math.min(i5 - 1, i7 - 1);
                if (iMin >= 0) {
                    while (p3.g.a(k0VarArr[i4], k0VarArr2[i4])) {
                        if (i4 != iMin) {
                            i4++;
                        }
                    }
                    return p3.g.f(k0VarArr[i4].s(), k0VarArr2[i4].s());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (d.r(mVar)) {
                return -1;
            }
            if (d.r(mVar2)) {
                return 1;
            }
        }
        return 0;
    }
}
