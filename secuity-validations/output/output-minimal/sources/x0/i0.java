package x0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    private static final n f5912a = new n(j3.q.k());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements PointerInputEventHandler, v3.i {

        /* renamed from: a, reason: collision with root package name */
        private final /* synthetic */ u3.p f5913a;

        a(u3.p pVar) {
            this.f5913a = pVar;
        }

        @Override // v3.i
        public final i3.e a() {
            return this.f5913a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof PointerInputEventHandler) && (obj instanceof v3.i)) {
                return v3.n.a(a(), ((v3.i) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final /* synthetic */ Object invoke(d0 d0Var, m3.d dVar) {
            return this.f5913a.f(d0Var, dVar);
        }
    }
}
