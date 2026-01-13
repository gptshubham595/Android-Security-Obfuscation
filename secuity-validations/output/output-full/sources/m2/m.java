package m2;

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m extends a.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a.a f2210a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f2211b;

    public m(a.a aVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f2210a = aVar;
        this.f2211b = threadPoolExecutor;
    }

    @Override // a.a
    public final void B(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f2211b;
        try {
            this.f2210a.B(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // a.a
    public final void C(i0.a aVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f2211b;
        try {
            this.f2210a.C(aVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
