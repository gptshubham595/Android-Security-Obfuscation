package m1;

import android.text.Layout;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final Layout.Alignment f2165a;

    /* renamed from: b, reason: collision with root package name */
    public static final Layout.Alignment f2166b;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (p3.g.a(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (p3.g.a(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f2165a = alignment;
        f2166b = alignment2;
    }
}
