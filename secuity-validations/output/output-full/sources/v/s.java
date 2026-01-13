package v;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final b1 f3343a = new b1("provider");

    /* renamed from: b, reason: collision with root package name */
    public static final b1 f3344b = new b1("provider");

    /* renamed from: c, reason: collision with root package name */
    public static final b1 f3345c = new b1("compositionLocalMap");

    /* renamed from: d, reason: collision with root package name */
    public static final b1 f3346d = new b1("providers");

    /* renamed from: e, reason: collision with root package name */
    public static final b1 f3347e = new b1("reference");

    /* renamed from: f, reason: collision with root package name */
    public static final b1.a0 f3348f = new b1.a0(5);

    public static final void a(List list, int i4, int i5) {
        int iE = e(i4, list);
        if (iE < 0) {
            iE = -(iE + 1);
        }
        while (iE < list.size() && ((n0) list.get(iE)).f3272b < i5) {
        }
    }

    public static final void b(b2 b2Var, ArrayList arrayList, int i4) {
        boolean zL = b2Var.l(i4);
        int[] iArr = b2Var.f3141b;
        if (zL) {
            arrayList.add(b2Var.n(i4));
            return;
        }
        int i5 = iArr[(i4 * 5) + 3] + i4;
        for (int i6 = i4 + 1; i6 < i5; i6 += iArr[(i6 * 5) + 3]) {
            b(b2Var, arrayList, i6);
        }
    }

    public static final void c(String str) {
        throw new j("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final Void d(String str) {
        throw new j("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final int e(int i4, List list) {
        int size = list.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            int iF = p3.g.f(((n0) list.get(i6)).f3272b, i4);
            if (iF < 0) {
                i5 = i6 + 1;
            } else {
                if (iF <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static final void f(f2 f2Var, int i4, Object obj) {
        int iH = f2Var.h(i4);
        Object[] objArr = f2Var.f3199c;
        Object obj2 = objArr[iH];
        objArr[iH] = k.f3242a;
        if (obj == obj2) {
            return;
        }
        c("Slot table is out of sync (expected " + obj + ", got " + obj2 + ')');
    }
}
