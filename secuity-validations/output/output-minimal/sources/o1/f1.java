package o1;

import android.text.Layout;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public static final f1 f3881a = new f1();

    /* renamed from: b, reason: collision with root package name */
    private static final Layout.Alignment f3882b;

    /* renamed from: c, reason: collision with root package name */
    private static final Layout.Alignment f3883c;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (v3.n.a(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (v3.n.a(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f3882b = alignment;
        f3883c = alignment2;
    }

    private f1() {
    }

    public final Layout.Alignment a(int i5) {
        return i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? Layout.Alignment.ALIGN_NORMAL : f3883c : f3882b : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
    }
}
