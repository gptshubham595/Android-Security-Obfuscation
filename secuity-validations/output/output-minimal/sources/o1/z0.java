package o1;

import android.text.StaticLayout;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final z0 f3930a = new z0();

    private z0() {
    }

    public static final boolean a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void b(StaticLayout.Builder builder, int i5, int i6) {
        builder.setLineBreakConfig(t0.a().setLineBreakStyle(i5).setLineBreakWordStyle(i6).build());
    }
}
