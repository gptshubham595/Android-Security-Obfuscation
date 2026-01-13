package androidx.compose.ui.platform;

import android.view.View;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface z2 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f931a = a.f932a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f932a = new a();

        private a() {
        }

        public final z2 a() {
            return b.f933b;
        }
    }

    u3.a a(androidx.compose.ui.platform.a aVar);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements z2 {

        /* renamed from: b, reason: collision with root package name */
        public static final b f933b = new b();

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class a extends v3.o implements u3.a {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.a f934n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ ViewOnAttachStateChangeListenerC0014b f935o;

            /* renamed from: p, reason: collision with root package name */
            final /* synthetic */ p2.b f936p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.platform.a aVar, ViewOnAttachStateChangeListenerC0014b viewOnAttachStateChangeListenerC0014b, p2.b bVar) {
                super(0);
                this.f934n = aVar;
                this.f935o = viewOnAttachStateChangeListenerC0014b;
                this.f936p = bVar;
            }

            @Override // u3.a
            public /* bridge */ /* synthetic */ Object a() {
                c();
                return i3.x.f2830a;
            }

            public final void c() {
                this.f934n.removeOnAttachStateChangeListener(this.f935o);
                p2.a.e(this.f934n, this.f936p);
            }
        }

        private b() {
        }

        @Override // androidx.compose.ui.platform.z2
        public u3.a a(final androidx.compose.ui.platform.a aVar) {
            ViewOnAttachStateChangeListenerC0014b viewOnAttachStateChangeListenerC0014b = new ViewOnAttachStateChangeListenerC0014b(aVar);
            aVar.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0014b);
            p2.b bVar = new p2.b() { // from class: androidx.compose.ui.platform.a3
            };
            p2.a.a(aVar, bVar);
            return new a(aVar, viewOnAttachStateChangeListenerC0014b, bVar);
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: androidx.compose.ui.platform.z2$b$b, reason: collision with other inner class name */
        public static final class ViewOnAttachStateChangeListenerC0014b implements View.OnAttachStateChangeListener {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.a f937m;

            ViewOnAttachStateChangeListenerC0014b(androidx.compose.ui.platform.a aVar) {
                this.f937m = aVar;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (p2.a.d(this.f937m)) {
                    return;
                }
                this.f937m.e();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }
        }
    }
}
