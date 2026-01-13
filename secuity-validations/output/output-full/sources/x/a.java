package x;

import i.b0;
import i.f0;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f3734a;

    public static final Object a(f0 f0Var) {
        Object objG = f0Var.g(null);
        if (objG == null) {
            return null;
        }
        if (!(objG instanceof b0)) {
            f0Var.j(null);
            return objG;
        }
        b0 b0Var = (b0) objG;
        if (b0Var.g()) {
            throw new NoSuchElementException("List is empty.");
        }
        int i4 = b0Var.f1471b - 1;
        Object objE = b0Var.e(i4);
        b0Var.j(i4);
        p3.g.c(objE, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (b0Var.g()) {
            f0Var.j(null);
        }
        if (b0Var.f1471b == 1) {
            f0Var.l(null, b0Var.d());
        }
        return objE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final i.b0 b(i.f0 r15) {
        /*
            boolean r0 = r15.i()
            if (r0 == 0) goto Le
            i.b0 r15 = i.k0.f1544b
            java.lang.String r0 = "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>"
            p3.g.c(r15, r0)
            return r15
        Le:
            i.b0 r0 = new i.b0
            r0.<init>()
            java.lang.Object[] r1 = r15.f1501c
            long[] r15 = r15.f1499a
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L88
            r3 = 0
            r4 = r3
        L1e:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L83
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L38:
            if (r9 >= r7) goto L81
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L7d
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            boolean r11 = r10 instanceof i.b0
            if (r11 == 0) goto L75
            i.b0 r10 = (i.b0) r10
            boolean r11 = r10.g()
            if (r11 == 0) goto L55
            goto L7d
        L55:
            int r11 = r0.f1471b
            int r12 = r10.f1471b
            int r11 = r11 + r12
            java.lang.Object[] r12 = r0.f1470a
            int r13 = r12.length
            if (r13 >= r11) goto L62
            r0.l(r11, r12)
        L62:
            java.lang.Object[] r11 = r0.f1470a
            java.lang.Object[] r12 = r10.f1470a
            int r13 = r0.f1471b
            int r14 = r10.f1471b
            e3.l.P(r12, r11, r13, r3, r14)
            int r11 = r0.f1471b
            int r10 = r10.f1471b
            int r11 = r11 + r10
            r0.f1471b = r11
            goto L7d
        L75:
            java.lang.String r11 = "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"
            p3.g.c(r10, r11)
            r0.a(r10)
        L7d:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L38
        L81:
            if (r7 != r8) goto L88
        L83:
            if (r4 == r2) goto L88
            int r4 = r4 + 1
            goto L1e
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x.a.b(i.f0):i.b0");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return p3.g.a(this.f3734a, ((a) obj).f3734a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3734a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.f3734a + ')';
    }
}
