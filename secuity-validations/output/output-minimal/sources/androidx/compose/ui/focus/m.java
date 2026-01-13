package androidx.compose.ui.focus;

import androidx.compose.ui.platform.p1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final a f215a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final int f216b = d(1);

    /* renamed from: c, reason: collision with root package name */
    private static final int f217c = d(0);

    /* renamed from: d, reason: collision with root package name */
    private static final int f218d = d(2);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return m.f216b;
        }

        public final int b() {
            return m.f218d;
        }

        private a() {
        }
    }

    public static final boolean c(int i5, d1.h hVar) {
        if (e(i5, f216b)) {
            return true;
        }
        if (e(i5, f217c)) {
            return !u0.a.f(((u0.b) d1.i.a(hVar, p1.f())).a(), u0.a.f5088b.b());
        }
        if (e(i5, f218d)) {
            return false;
        }
        throw new IllegalStateException("Unknown Focusability");
    }

    public static final boolean e(int i5, int i6) {
        return i5 == i6;
    }

    private static int d(int i5) {
        return i5;
    }
}
