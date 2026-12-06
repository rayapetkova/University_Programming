const graph = {
    nodes: [
        { id: 'A', x: 110, y: 110 },
        { id: 'B', x: 290, y: 70 },
        { id: 'C', x: 240, y: 240 },
        { id: 'D', x: 470, y: 110 },
        { id: 'E', x: 440, y: 290 }
    ],
    edges: [
        { u: 'A', v: 'B', w: 2 },
        { u: 'A', v: 'C', w: 3 },
        { u: 'B', v: 'C', w: 1 },
        { u: 'B', v: 'D', w: 4 },
        { u: 'C', v: 'D', w: 5 },
        { u: 'C', v: 'E', w: 6 },
        { u: 'D', v: 'E', w: 7 }
    ]
};

let visited = new Set();
let mstEdges = [];
let rejectedEdges = [];
let pq = [];

function resetAndStart() {
    visited = new Set();
    mstEdges = [];
    rejectedEdges = [];
    pq = [];

    const start = graph.nodes[0].id;
    visited.add(start);
    addEdgesToPQ(start);
    draw();

    setTimeout(stepLoop, 1100);
}

function addEdgesToPQ(nodeId) {
    graph.edges.forEach(e => {
        if (e.u === nodeId && !visited.has(e.v)) {
            pq.push({ u: e.u, v: e.v, w: e.w });
        } else if (e.v === nodeId && !visited.has(e.u)) {
            pq.push({ u: e.v, v: e.u, w: e.w });
        }
    });
    pq.sort((a, b) => a.w - b.w);
}

function stepLoop() {
    if (visited.size >= graph.nodes.length || pq.length === 0) {
        draw();
        // Пауза от 2.5 секунди след края и автоматичен рестарт
        setTimeout(resetAndStart, 2500);
        return;
    }

    const best = pq.shift();

    if (visited.has(best.v)) {
        rejectedEdges.push(best);
        draw();
        setTimeout(stepLoop, 900);
        return;
    }

    visited.add(best.v);
    mstEdges.push(best);
    addEdgesToPQ(best.v);
    draw();

    setTimeout(stepLoop, 1100);
}

function isSameEdge(e1, e2) {
    return (e1.u === e2.u && e1.v === e2.v) || (e1.u === e2.v && e1.v === e2.u);
}

function draw() {
    const svg = document.getElementById('graphSvg');
    svg.innerHTML = '';

    graph.edges.forEach(e => {
        const n1 = graph.nodes.find(n => n.id === e.u);
        const n2 = graph.nodes.find(n => n.id === e.v);

        let stroke = '#334155';
        let width = 3;
        let dash = '';

        if (mstEdges.some(m => isSameEdge(m, e))) {
            stroke = '#10b981';
            width = 6;
        } else if (pq.some(p => isSameEdge(p, e))) {
            stroke = '#f59e0b';
            width = 3.5;
            dash = '6,4';
        } else if (rejectedEdges.some(r => isSameEdge(r, e))) {
            stroke = '#ef4444';
            width = 2;
            dash = '4,4';
        }

        const line = document.createElementNS('http://www.w3.org/2000/svg', 'line');
        line.setAttribute('x1', n1.x);
        line.setAttribute('y1', n1.y);
        line.setAttribute('x2', n2.x);
        line.setAttribute('y2', n2.y);
        line.setAttribute('stroke', stroke);
        line.setAttribute('stroke-width', width);
        if (dash) line.setAttribute('stroke-dasharray', dash);
        svg.appendChild(line);

        const mx = (n1.x + n2.x) / 2;
        const my = (n1.y + n2.y) / 2;

        const rect = document.createElementNS('http://www.w3.org/2000/svg', 'rect');
        rect.setAttribute('x', mx - 14);
        rect.setAttribute('y', my - 13);
        rect.setAttribute('width', 28);
        rect.setAttribute('height', 24);
        rect.setAttribute('rx', 6);
        rect.setAttribute('fill', '#0f172a');
        rect.setAttribute('stroke', stroke);
        rect.setAttribute('stroke-width', 1.8);
        svg.appendChild(rect);

        const text = document.createElementNS('http://www.w3.org/2000/svg', 'text');
        text.setAttribute('x', mx);
        text.setAttribute('y', my + 4);
        text.setAttribute('text-anchor', 'middle');
        text.setAttribute('fill', '#f8fafc');
        text.setAttribute('font-size', '14');
        text.setAttribute('font-weight', 'bold');
        text.textContent = e.w;
        svg.appendChild(text);
    });

    graph.nodes.forEach(n => {
        const isVisited = visited.has(n.id);
        const circle = document.createElementNS('http://www.w3.org/2000/svg', 'circle');
        circle.setAttribute('cx', n.x);
        circle.setAttribute('cy', n.y);
        circle.setAttribute('r', 24);
        circle.setAttribute('fill', isVisited ? '#10b981' : '#1e293b');
        circle.setAttribute('stroke', isVisited ? '#a7f3d0' : '#64748b');
        circle.setAttribute('stroke-width', 3);
        svg.appendChild(circle);

        const label = document.createElementNS('http://www.w3.org/2000/svg', 'text');
        label.setAttribute('x', n.x);
        label.setAttribute('y', n.y + 5);
        label.setAttribute('text-anchor', 'middle');
        label.setAttribute('fill', isVisited ? '#052e16' : '#f8fafc');
        label.setAttribute('font-size', '16');
        label.setAttribute('font-weight', 'bold');
        label.textContent = n.id;
        svg.appendChild(label);
    });
}

window.onload = resetAndStart;