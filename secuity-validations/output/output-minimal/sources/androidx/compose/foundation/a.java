package androidx.compose.foundation;

import androidx.compose.ui.platform.g2;
import androidx.compose.ui.platform.h2;
import i0.k;
import i3.x;
import p0.v1;
import u3.l;
import v3.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: androidx.compose.foundation.a$a, reason: collision with other inner class name */
    public static final class C0001a extends o implements l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ long f77n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ v1 f78o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0001a(long j5, v1 v1Var) {
            super(1);
            this.f77n = j5;
            this.f78o = v1Var;
        }

        public final void c(h2 h2Var) {
            throw null;
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            e.b.a(obj);
            c(null);
            return x.f2830a;
        }
    }

    public static final k a(k kVar, long j5, v1 v1Var) {
        return kVar.e(new BackgroundElement(j5, null, 1.0f, v1Var, g2.b() ? new C0001a(j5, v1Var) : g2.a(), 2, null));
    }
}
