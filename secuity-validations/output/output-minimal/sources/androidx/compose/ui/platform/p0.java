package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p0 implements w2 {

    /* renamed from: a, reason: collision with root package name */
    private final View f754a;

    /* renamed from: b, reason: collision with root package name */
    private ActionMode f755b;

    /* renamed from: c, reason: collision with root package name */
    private final f1.a f756c = new f1.a(new a(), null, null, null, null, null, null, 126, null);

    /* renamed from: d, reason: collision with root package name */
    private x2 f757d = x2.f919n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {
        a() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            p0.this.f755b = null;
        }
    }

    public p0(View view) {
        this.f754a = view;
    }
}
