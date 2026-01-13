package a3;

import a3.h;
import android.os.Bundle;
import i3.x;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: c, reason: collision with root package name */
    public static final a f51c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final c3.b f52a;

    /* renamed from: b, reason: collision with root package name */
    private final f f53b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x c(i iVar) {
            iVar.f().a(new b(iVar));
            return x.f2830a;
        }

        public final h b(final i iVar) {
            n.e(iVar, "owner");
            return new h(new c3.b(iVar, new u3.a() { // from class: a3.g
                @Override // u3.a
                public final Object a() {
                    return h.a.c(iVar);
                }
            }), null);
        }

        private a() {
        }
    }

    public /* synthetic */ h(c3.b bVar, v3.h hVar) {
        this(bVar);
    }

    public final f a() {
        return this.f53b;
    }

    public final void b() {
        this.f52a.f();
    }

    public final void c(Bundle bundle) {
        this.f52a.h(bundle);
    }

    public final void d(Bundle bundle) {
        n.e(bundle, "outBundle");
        this.f52a.i(bundle);
    }

    private h(c3.b bVar) {
        this.f52a = bVar;
        this.f53b = new f(bVar);
    }
}
