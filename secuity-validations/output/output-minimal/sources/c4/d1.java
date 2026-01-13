package c4;

import c4.d1;
import java.io.Closeable;
import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d1 extends d0 implements Closeable, AutoCloseable {

    /* renamed from: o, reason: collision with root package name */
    public static final a f1420o = new a(null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends m3.b {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final d1 d(g.b bVar) {
            if (bVar instanceof d1) {
                return (d1) bVar;
            }
            return null;
        }

        private a() {
            super(d0.f1419n, new u3.l() { // from class: c4.c1
                @Override // u3.l
                public final Object i(Object obj) {
                    return d1.a.d((g.b) obj);
                }
            });
        }
    }
}
