package p0;

import android.graphics.Shader;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class p0 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends t1 {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ Shader f4051f;

        a(Shader shader) {
            this.f4051f = shader;
        }

        @Override // p0.t1
        public Shader b(long j5) {
            return this.f4051f;
        }
    }

    public static final t1 a(Shader shader) {
        return new a(shader);
    }
}
