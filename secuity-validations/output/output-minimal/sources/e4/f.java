package e4;

import h4.d0;
import h4.g0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final m f1965a = new m(-1, null, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final int f1966b = g0.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f1967c = g0.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* renamed from: d, reason: collision with root package name */
    public static final d0 f1968d = new d0("BUFFERED");

    /* renamed from: e, reason: collision with root package name */
    private static final d0 f1969e = new d0("SHOULD_BUFFER");

    /* renamed from: f, reason: collision with root package name */
    private static final d0 f1970f = new d0("S_RESUMING_BY_RCV");

    /* renamed from: g, reason: collision with root package name */
    private static final d0 f1971g = new d0("RESUMING_BY_EB");

    /* renamed from: h, reason: collision with root package name */
    private static final d0 f1972h = new d0("POISONED");

    /* renamed from: i, reason: collision with root package name */
    private static final d0 f1973i = new d0("DONE_RCV");

    /* renamed from: j, reason: collision with root package name */
    private static final d0 f1974j = new d0("INTERRUPTED_SEND");

    /* renamed from: k, reason: collision with root package name */
    private static final d0 f1975k = new d0("INTERRUPTED_RCV");

    /* renamed from: l, reason: collision with root package name */
    private static final d0 f1976l = new d0("CHANNEL_CLOSED");

    /* renamed from: m, reason: collision with root package name */
    private static final d0 f1977m = new d0("SUSPEND");

    /* renamed from: n, reason: collision with root package name */
    private static final d0 f1978n = new d0("SUSPEND_NO_WAITER");

    /* renamed from: o, reason: collision with root package name */
    private static final d0 f1979o = new d0("FAILED");

    /* renamed from: p, reason: collision with root package name */
    private static final d0 f1980p = new d0("NO_RECEIVE_RESULT");

    /* renamed from: q, reason: collision with root package name */
    private static final d0 f1981q = new d0("CLOSE_HANDLER_CLOSED");

    /* renamed from: r, reason: collision with root package name */
    private static final d0 f1982r = new d0("CLOSE_HANDLER_INVOKED");

    /* renamed from: s, reason: collision with root package name */
    private static final d0 f1983s = new d0("NO_CLOSE_CAUSE");

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* synthetic */ class a extends v3.l implements u3.p {

        /* renamed from: v, reason: collision with root package name */
        public static final a f1984v = new a();

        a() {
            super(2, f.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            return o(((Number) obj).longValue(), (m) obj2);
        }

        public final m o(long j5, m mVar) {
            return f.x(j5, mVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(int i5) {
        if (i5 == 0) {
            return 0L;
        }
        if (i5 != Integer.MAX_VALUE) {
            return i5;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(c4.k kVar, Object obj, u3.q qVar) {
        Object objI = kVar.I(obj, null, qVar);
        if (objI == null) {
            return false;
        }
        kVar.K(objI);
        return true;
    }

    static /* synthetic */ boolean C(c4.k kVar, Object obj, u3.q qVar, int i5, Object obj2) {
        if ((i5 & 2) != 0) {
            qVar = null;
        }
        return B(kVar, obj, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j5, boolean z4) {
        return (z4 ? 4611686018427387904L : 0L) + j5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j5, int i5) {
        return (i5 << 60) + j5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m x(long j5, m mVar) {
        return new m(j5, mVar, mVar.y(), 0);
    }

    public static final z3.d y() {
        return a.f1984v;
    }

    public static final d0 z() {
        return f1976l;
    }
}
