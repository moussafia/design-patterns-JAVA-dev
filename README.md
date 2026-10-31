<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Design Patterns</title>
<style>
  :root{
    --bg:#0d1117; --panel:#161b22; --border:#30363d;
    --text:#e6edf3; --muted:#9da7b3; --accent:#58a6ff;
    --accent2:#3fb950; --accent3:#d29922; --code:#1f2630;
  }
  *{box-sizing:border-box}
  body{
    margin:0; background:var(--bg); color:var(--text);
    font-family:-apple-system,BlinkMacSystemFont,"Segoe UI",Helvetica,Arial,sans-serif;
    line-height:1.65; font-size:16px;
  }
  .wrap{max-width:900px; margin:0 auto; padding:32px 20px 80px}
  header{
    text-align:center; padding:40px 20px; border:1px solid var(--border);
    border-radius:14px; background:linear-gradient(135deg,#161b22,#0d1117);
    margin-bottom:32px;
  }
  header h1{margin:0; font-size:2.4rem; letter-spacing:.5px}
  header p{margin:10px 0 0; color:var(--muted)}
  .badges{margin-top:16px; display:flex; gap:8px; justify-content:center; flex-wrap:wrap}
  .badge{
    background:var(--code); border:1px solid var(--border); color:var(--accent);
    padding:4px 12px; border-radius:20px; font-size:.8rem;
  }
  h2{
    font-size:1.5rem; margin-top:44px; padding-bottom:8px;
    border-bottom:2px solid var(--border);
  }
  h2 .ico{color:var(--accent); margin-right:8px}
  h3{font-size:1.15rem; margin-top:26px; color:var(--text)}
  section{
    background:var(--panel); border:1px solid var(--border);
    border-radius:12px; padding:4px 24px 24px; margin-bottom:24px;
  }
  ul{padding-left:22px}
  li{margin:6px 0}
  code{
    background:var(--code); padding:2px 7px; border-radius:6px;
    font-family:"SFMono-Regular",Consolas,monospace; font-size:.9em; color:#79c0ff;
  }
  .pill{
    display:inline-block; background:var(--code); border:1px solid var(--border);
    padding:3px 10px; border-radius:6px; margin:3px; font-size:.9rem;
  }
  .note{
    border-left:4px solid var(--accent3); background:rgba(210,153,34,.08);
    padding:12px 16px; border-radius:0 8px 8px 0; margin:16px 0; color:#f0e3c0;
  }
  .tip{
    border-left:4px solid var(--accent2); background:rgba(63,185,80,.08);
    padding:12px 16px; border-radius:0 8px 8px 0; margin:16px 0; color:#c8e6cd;
  }
  .grid{display:grid; grid-template-columns:repeat(auto-fit,minmax(230px,1fr)); gap:14px; margin-top:14px}
  .card{background:var(--code); border:1px solid var(--border); border-radius:10px; padding:16px}
  .card h4{margin:0 0 8px; color:var(--accent)}
  .diagram{text-align:center; margin:20px 0}
  .diagram figcaption{color:var(--muted); font-size:.9rem; margin-top:8px}
  table{width:100%; border-collapse:collapse; margin-top:14px; font-size:.95rem}
  th,td{border:1px solid var(--border); padding:10px 12px; text-align:left}
  th{background:var(--code); color:var(--accent)}
  .toc{columns:2; column-gap:30px}
  .toc a{color:var(--accent); text-decoration:none}
  .toc a:hover{text-decoration:underline}
  @media(max-width:600px){ .toc{columns:1} header h1{font-size:1.8rem} }
</style>
</head>
<body>
<div class="wrap">

  <header>
    <h1>🧩 Design Patterns</h1>
    <p>Notes de cours — Programmation Orientée Objet &amp; Patrons de conception</p>
    <div class="badges">
      <span class="badge">OOP</span>
      <span class="badge">Gang of Four</span>
      <span class="badge">Architecture</span>
      <span class="badge">UML</span>
    </div>
  </header>

  <section>
    <h2><span class="ico">📑</span>Sommaire</h2>
    <div class="toc">
      <a href="#concepts">1. Concepts fondamentaux OOP</a><br>
      <a href="#pourquoi">2. Pourquoi l'orienté objet&nbsp;?</a><br>
      <a href="#reutilisation">3. Réutilisation des classes</a><br>
      <a href="#categories">4. Catégories de Design Patterns</a><br>
      <a href="#heritage">5. Héritage</a><br>
      <a href="#composition">6. Composition</a><br>
      <a href="#interface">7. Interface vs Héritage</a><br>
      <a href="#strategy">8. Pattern Strategy</a><br>
    </div>
  </section>

  <section id="concepts">
    <h2><span class="ico">🎯</span>1. Concepts fondamentaux OOP</h2>
    <div>
      <span class="pill">Classe</span>
      <span class="pill">Objet</span>
      <span class="pill">Encapsulation</span>
      <span class="pill">Héritage</span>
      <span class="pill">Polymorphisme</span>
    </div>
  </section>

  <section id="pourquoi">
    <h2><span class="ico">❓</span>2. Pourquoi l'orienté objet a-t-il été créé&nbsp;?</h2>

    <h3>1 · Faciliter la réutilisation du code</h3>
    <ul>
      <li>Instancier les classes existantes (<strong>composition</strong>)</li>
      <li><strong>Héritage</strong> (classes dérivées)</li>
      <li>Utiliser les membres <strong>statiques</strong> d'une classe</li>
      <li>Réutilisation des <strong>frameworks</strong></li>
    </ul>

    <h3>2 · Créer des applications faciles à maintenir</h3>
    <div class="note">
      <strong>Principe Ouvert/Fermé (OCP)</strong> : une application doit être
      <em>fermée à la modification</em> et <em>ouverte à l'extension</em>.
    </div>

    <h3>3 · Créer des applications sécurisées</h3>
    <h3>4 · Créer des applications distribuées</h3>

    <h3>5 · Séparer les différents aspects d'une application</h3>
    <div class="grid">
      <div class="card"><h4>Métier</h4>Logique et règles de gestion de l'application.</div>
      <div class="card"><h4>Présentation</h4>Web, mobile, desktop…</div>
      <div class="card"><h4>Technique</h4>ORM, Sécurité, Persistance…</div>
    </div>
  </section>

  <section id="reutilisation">
    <h2><span class="ico">♻️</span>3. Réutilisation des classes</h2>
    <table>
      <tr><th>Portée</th><th>Mécanisme</th></tr>
      <tr><td>Portée <strong>classe</strong></td><td>Héritage</td></tr>
      <tr><td>Portée <strong>objet / instance</strong></td><td>Instanciation (composition)</td></tr>
    </table>
  </section>

  <section id="categories">
    <h2><span class="ico">🗂️</span>4. Les catégories de Design Patterns</h2>
    <p>Les patrons de conception du <strong>Gang of Four (GoF)</strong> se répartissent en 3 catégories&nbsp;:</p>
    <div class="grid">
      <div class="card"><h4>Création</h4>Gestion de l'instanciation des objets.</div>
      <div class="card"><h4>Structure</h4>Organisation des classes → <code>diagramme de classe</code></div>
      <div class="card"><h4>Comportement</h4>Interactions &amp; états → <code>diagramme de transition</code></div>
    </div>

    <div class="tip">
      <strong>Deux niveaux de patterns :</strong><br>
      • Patterns <strong>GoF</strong> → patterns <em>techniques</em><br>
      • <code>IoC</code>, <code>MVC</code>, <code>CQRS</code>, <code>Event Sourcing</code> → patterns <em>d'architecture</em>
    </div>
  </section>

  <section id="heritage">
    <h2><span class="ico">🧬</span>5. Héritage</h2>
    <p>L'héritage répond aux questions&nbsp;:</p>
    <ul>
      <li>« <strong>est un…</strong> »</li>
      <li>« <strong>est une sorte de…</strong> »</li>
    </ul>
    <p><em>Exemple :</em> un <code>CompteEpargne</code> <strong>est un</strong> <code>Compte</code>.</p>

    <figure class="diagram">
      <svg width="320" height="330" viewBox="0 0 320 330" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Diagramme de classe héritage">
        <!-- Classe mère -->
        <g>
          <rect x="85" y="20" width="150" height="90" rx="4" fill="#1f2630" stroke="#58a6ff" stroke-width="1.5"/>
          <line x1="85" y1="46" x2="235" y2="46" stroke="#58a6ff" stroke-width="1"/>
          <line x1="85" y1="82" x2="235" y2="82" stroke="#58a6ff" stroke-width="1"/>
          <text x="160" y="39" fill="#e6edf3" font-family="monospace" font-size="14" font-weight="bold" text-anchor="middle">Compte</text>
          <text x="95" y="63" fill="#9da7b3" font-family="monospace" font-size="11"># solde</text>
          <text x="95" y="76" fill="#9da7b3" font-family="monospace" font-size="11"># numero</text>
          <text x="95" y="99" fill="#79c0ff" font-family="monospace" font-size="11">+ verser()</text>
        </g>
        <!-- Flèche héritage (triangle creux) -->
        <line x1="160" y1="110" x2="160" y2="200" stroke="#9da7b3" stroke-width="1.5"/>
        <polygon points="160,110 150,130 170,130" fill="#0d1117" stroke="#9da7b3" stroke-width="1.5"/>
        <!-- Classe fille -->
        <g>
          <rect x="70" y="200" width="180" height="100" rx="4" fill="#1f2630" stroke="#3fb950" stroke-width="1.5"/>
          <line x1="70" y1="226" x2="250" y2="226" stroke="#3fb950" stroke-width="1"/>
          <line x1="70" y1="262" x2="250" y2="262" stroke="#3fb950" stroke-width="1"/>
          <text x="160" y="219" fill="#e6edf3" font-family="monospace" font-size="14" font-weight="bold" text-anchor="middle">CompteEpargne</text>
          <text x="80" y="243" fill="#9da7b3" font-family="monospace" font-size="11"># tauxInteret</text>
          <text x="80" y="256" fill="#9da7b3" font-family="monospace" font-size="11"># plafond</text>
          <text x="80" y="279" fill="#79c0ff" font-family="monospace" font-size="11">+ calculerInteret()</text>
        </g>
      </svg>
      <figcaption>Héritage — <code>CompteEpargne</code> hérite de <code>Compte</code></figcaption>
    </figure>

    <div class="note">
      ⚠️ L'héritage crée un <strong>couplage fort</strong> entre la classe mère et la classe fille.
    </div>
  </section>

  <section id="composition">
    <h2><span class="ico">🔗</span>6. Composition</h2>
    <p>La composition répond aux questions&nbsp;:</p>
    <ul>
      <li>« <strong>a un…</strong> »</li>
      <li>« <strong>a plusieurs…</strong> »</li>
    </ul>
    <p><em>Exemple :</em> un <code>Etudiant</code> est inscrit à <strong>plusieurs</strong> <code>Modules</code>.</p>

    <figure class="diagram">
      <svg width="420" height="130" viewBox="0 0 420 130" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Diagramme de classe composition">
        <!-- Etudiant -->
        <rect x="20" y="40" width="130" height="50" rx="4" fill="#1f2630" stroke="#58a6ff" stroke-width="1.5"/>
        <text x="85" y="70" fill="#e6edf3" font-family="monospace" font-size="14" font-weight="bold" text-anchor="middle">Etudiant</text>
        <!-- Ligne + losange plein (composition) -->
        <line x1="150" y1="65" x2="270" y2="65" stroke="#9da7b3" stroke-width="1.5"/>
        <polygon points="150,65 165,58 180,65 165,72" fill="#d29922" stroke="#d29922"/>
        <text x="210" y="56" fill="#9da7b3" font-family="monospace" font-size="11" text-anchor="middle">inscrit</text>
        <text x="190" y="80" fill="#3fb950" font-family="monospace" font-size="12">1</text>
        <text x="258" y="80" fill="#3fb950" font-family="monospace" font-size="12">*</text>
        <!-- Module -->
        <rect x="270" y="40" width="130" height="50" rx="4" fill="#1f2630" stroke="#58a6ff" stroke-width="1.5"/>
        <text x="335" y="70" fill="#e6edf3" font-family="monospace" font-size="14" font-weight="bold" text-anchor="middle">Module</text>
      </svg>
      <figcaption>Composition — un <code>Etudiant</code> « a plusieurs » <code>Modules</code> (1 → *)</figcaption>
    </figure>
  </section>

  <section id="interface">
    <h2><span class="ico">🧩</span>7. Interface vs Héritage</h2>
    <div class="tip">
      ✅ Une <strong>interface</strong> est souvent préférable à <code>extends</code> :
      on peut <strong>implémenter plusieurs interfaces</strong>, alors qu'on ne peut
      <strong>pas hériter de plusieurs classes</strong> (pas d'héritage multiple).
    </div>
    <table>
      <tr><th></th><th>Héritage (<code>extends</code>)</th><th>Interface (<code>implements</code>)</th></tr>
      <tr><td>Multiplicité</td><td>Une seule classe mère</td><td>Plusieurs interfaces</td></tr>
      <tr><td>Couplage</td><td>Fort</td><td>Faible</td></tr>
      <tr><td>Relation</td><td>« est un »</td><td>« se comporte comme »</td></tr>
    </table>
  </section>

  <section id="strategy">
    <h2><span class="ico">♟️</span>8. Pattern Strategy</h2>

    <div class="tip">
      <strong>Définition :</strong> définir une <strong>famille d'algorithmes</strong>,
      encapsuler chacun d'eux et les rendre <strong>interchangeables</strong>, tout en
      garantissant que chaque algorithme puisse évoluer <em>indépendamment</em> des clients qui l'utilisent.
    </div>

    <p><span class="pill">📂 Catégorie : Comportement</span></p>

    <h3>Vocabulaire</h3>
    <ul>
      <li><strong>Famille d'algorithmes</strong> : ensemble des algorithmes qui réalisent le
        <em>même objectif</em>.<br>
        <em>Exemple :</em> <code>tri fusion</code>, <code>tri à bulle</code>, <code>tri rapide</code>.</li>
      <li><strong>Encapsuler</strong> : placer chaque algorithme (méthode) dans une
        <em>classe séparée</em>.</li>
    </ul>

    <figure class="diagram">
      <svg width="100%" style="max-width:620px;height:auto" viewBox="0 0 640 340" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Diagramme de classe du pattern Strategy appliqué au tri">
        <!-- Client -->
        <rect x="20" y="42" width="140" height="68" rx="4" fill="#1f2630" stroke="#58a6ff" stroke-width="1.5"/>
        <line x1="20" y1="68" x2="160" y2="68" stroke="#58a6ff" stroke-width="1"/>
        <text x="90" y="61" fill="#e6edf3" font-family="monospace" font-size="14" font-weight="bold" text-anchor="middle">Client</text>
        <text x="30" y="92" fill="#9da7b3" font-family="monospace" font-size="11">- tri: ITri</text>

        <!-- Association Client -> ITri -->
        <line x1="160" y1="76" x2="245" y2="76" stroke="#9da7b3" stroke-width="1.5"/>
        <line x1="245" y1="76" x2="235" y2="71" stroke="#9da7b3" stroke-width="1.5"/>
        <line x1="245" y1="76" x2="235" y2="81" stroke="#9da7b3" stroke-width="1.5"/>
        <text x="202" y="69" fill="#9da7b3" font-family="monospace" font-size="11" text-anchor="middle">tri</text>

        <!-- Interface ITri -->
        <rect x="250" y="35" width="170" height="82" rx="4" fill="#1f2630" stroke="#d29922" stroke-width="1.5"/>
        <line x1="250" y1="85" x2="420" y2="85" stroke="#d29922" stroke-width="1"/>
        <text x="335" y="54" fill="#9da7b3" font-family="monospace" font-size="10" font-style="italic" text-anchor="middle">&#171;interface&#187;</text>
        <text x="335" y="74" fill="#e6edf3" font-family="monospace" font-size="14" font-weight="bold" text-anchor="middle">ITri</text>
        <text x="262" y="106" fill="#79c0ff" font-family="monospace" font-size="11">+ trier()</text>

        <!-- Rake de réalisation (implements) -->
        <polygon points="335,117 325,134 345,134" fill="#0d1117" stroke="#9da7b3" stroke-width="1.5"/>
        <line x1="335" y1="134" x2="335" y2="190" stroke="#9da7b3" stroke-width="1.5" stroke-dasharray="5,4"/>
        <line x1="180" y1="190" x2="490" y2="190" stroke="#9da7b3" stroke-width="1.5" stroke-dasharray="5,4"/>
        <line x1="180" y1="190" x2="180" y2="252" stroke="#9da7b3" stroke-width="1.5" stroke-dasharray="5,4"/>
        <line x1="335" y1="190" x2="335" y2="252" stroke="#9da7b3" stroke-width="1.5" stroke-dasharray="5,4"/>
        <line x1="490" y1="190" x2="490" y2="252" stroke="#9da7b3" stroke-width="1.5" stroke-dasharray="5,4"/>

        <!-- Implémentations = famille d'algorithmes -->
        <rect x="120" y="252" width="120" height="52" rx="4" fill="#1f2630" stroke="#3fb950" stroke-width="1.5"/>
        <text x="180" y="283" fill="#e6edf3" font-family="monospace" font-size="12" font-weight="bold" text-anchor="middle">TriFusion</text>

        <rect x="275" y="252" width="120" height="52" rx="4" fill="#1f2630" stroke="#3fb950" stroke-width="1.5"/>
        <text x="335" y="283" fill="#e6edf3" font-family="monospace" font-size="12" font-weight="bold" text-anchor="middle">TriBulle</text>

        <rect x="430" y="252" width="120" height="52" rx="4" fill="#1f2630" stroke="#3fb950" stroke-width="1.5"/>
        <text x="490" y="283" fill="#e6edf3" font-family="monospace" font-size="12" font-weight="bold" text-anchor="middle">TriRapide</text>

        <!-- Accolade famille d'algorithmes -->
        <text x="335" y="328" fill="#3fb950" font-family="monospace" font-size="11" text-anchor="middle">▲ famille d'algorithmes ▲</text>
      </svg>
      <figcaption>Pattern Strategy — le <code>Client</code> dépend de l'interface <code>ITri</code>,
        pas d'une implémentation précise</figcaption>
    </figure>

    <div class="note">
      Les classes <code>TriFusion</code>, <code>TriBulle</code> et <code>TriRapide</code> forment la
      <strong>famille d'algorithmes</strong> : elles sont <strong>interchangeables</strong> car
      toutes implémentent <code>ITri.trier()</code>. Le <code>Client</code> manipule un
      <code>ITri</code> sans connaître l'algorithme concret → on peut en ajouter un nouveau
      sans modifier le client (principe <em>ouvert/fermé</em>).
    </div>
  </section>

</div>
</body>
</html>
