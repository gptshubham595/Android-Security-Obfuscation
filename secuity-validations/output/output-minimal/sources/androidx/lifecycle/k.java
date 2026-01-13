package androidx.lifecycle;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private androidx.lifecycle.b f1118a = new androidx.lifecycle.b(null);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        private static final /* synthetic */ p3.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final C0019a Companion;
        public static final a ON_CREATE = new a("ON_CREATE", 0);
        public static final a ON_START = new a("ON_START", 1);
        public static final a ON_RESUME = new a("ON_RESUME", 2);
        public static final a ON_PAUSE = new a("ON_PAUSE", 3);
        public static final a ON_STOP = new a("ON_STOP", 4);
        public static final a ON_DESTROY = new a("ON_DESTROY", 5);
        public static final a ON_ANY = new a("ON_ANY", 6);

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: androidx.lifecycle.k$a$a, reason: collision with other inner class name */
        public static final class C0019a {

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: androidx.lifecycle.k$a$a$a, reason: collision with other inner class name */
            public static final /* synthetic */ class C0020a {

                /* renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f1119a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.f1123o.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.f1124p.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.f1125q.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.f1121m.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[b.f1122n.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    f1119a = iArr;
                }
            }

            public /* synthetic */ C0019a(v3.h hVar) {
                this();
            }

            public final a a(b bVar) {
                v3.n.e(bVar, "state");
                int i5 = C0020a.f1119a[bVar.ordinal()];
                if (i5 == 1) {
                    return a.ON_DESTROY;
                }
                if (i5 == 2) {
                    return a.ON_STOP;
                }
                if (i5 != 3) {
                    return null;
                }
                return a.ON_PAUSE;
            }

            public final a b(b bVar) {
                v3.n.e(bVar, "state");
                int i5 = C0020a.f1119a[bVar.ordinal()];
                if (i5 == 1) {
                    return a.ON_START;
                }
                if (i5 == 2) {
                    return a.ON_RESUME;
                }
                if (i5 != 5) {
                    return null;
                }
                return a.ON_CREATE;
            }

            private C0019a() {
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final /* synthetic */ class b {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f1120a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.ON_START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.ON_PAUSE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.ON_RESUME.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[a.ON_DESTROY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f1120a = iArr;
            }
        }

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = p3.b.a(aVarArrA);
            Companion = new C0019a(null);
        }

        private a(String str, int i5) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{ON_CREATE, ON_START, ON_RESUME, ON_PAUSE, ON_STOP, ON_DESTROY, ON_ANY};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final b b() {
            switch (b.f1120a[ordinal()]) {
                case 1:
                case 2:
                    return b.f1123o;
                case 3:
                case 4:
                    return b.f1124p;
                case 5:
                    return b.f1125q;
                case 6:
                    return b.f1121m;
                case 7:
                    throw new IllegalArgumentException(this + " has no target state");
                default:
                    throw new i3.l();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {

        /* renamed from: m, reason: collision with root package name */
        public static final b f1121m = new b("DESTROYED", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final b f1122n = new b("INITIALIZED", 1);

        /* renamed from: o, reason: collision with root package name */
        public static final b f1123o = new b("CREATED", 2);

        /* renamed from: p, reason: collision with root package name */
        public static final b f1124p = new b("STARTED", 3);

        /* renamed from: q, reason: collision with root package name */
        public static final b f1125q = new b("RESUMED", 4);

        /* renamed from: r, reason: collision with root package name */
        private static final /* synthetic */ b[] f1126r;

        /* renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ p3.a f1127s;

        static {
            b[] bVarArrA = a();
            f1126r = bVarArrA;
            f1127s = p3.b.a(bVarArrA);
        }

        private b(String str, int i5) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f1121m, f1122n, f1123o, f1124p, f1125q};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f1126r.clone();
        }

        public final boolean b(b bVar) {
            v3.n.e(bVar, "state");
            return compareTo(bVar) >= 0;
        }
    }

    public abstract void a(n nVar);

    public abstract b b();

    public abstract void c(n nVar);
}
