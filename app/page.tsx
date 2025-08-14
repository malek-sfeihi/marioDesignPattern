// "use client"
//
// import { useState, useEffect, useRef } from "react"
// import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
// import { Button } from "@/components/ui/button"
// import { Badge } from "@/components/ui/badge"
// import { Progress } from "@/components/ui/progress"
// import { Separator } from "@/components/ui/separator"
//
// // Types pour simuler la logique Java
// type MarioState = "Small" | "Super" | "Fire" | "Ice" | "Invincible"
// type PowerUp = "SuperPower" | "FirePower" | "IcePower" | "SpeedBoost" | "Shield" | "Flying" | "DoubleJump"
// type Enemy = "Goomba" | "Koopa" | "Bowser" | "PiranhaPlant" | "Lakitu"
//
// interface MarioData {
//     state: MarioState
//     powerUps: PowerUp[]
//     health: number
//     maxHealth: number
//     speed: number
//     strength: number
//     score: number
//     energy: number
//     position: { x: number; y: number }
//     isJumping: boolean
//     isAttacking: boolean
// }
//
// interface EnemyData {
//     type: Enemy
//     health: number
//     position: { x: number; y: number }
//     isAlive: boolean
// }
//
// export default function SuperMarioGame() {
//     const canvasRef = useRef<HTMLCanvasElement>(null)
//     const [mario, setMario] = useState<MarioData>({
//         state: "Small",
//         powerUps: [],
//         health: 1,
//         maxHealth: 1,
//         speed: 100,
//         strength: 10,
//         score: 0,
//         energy: 100,
//         position: { x: 100, y: 300 },
//         isJumping: false,
//         isAttacking: false,
//     })
//
//     const [enemies, setEnemies] = useState<EnemyData[]>([
//         { type: "Goomba", health: 10, position: { x: 400, y: 320 }, isAlive: true },
//         { type: "Koopa", health: 20, position: { x: 600, y: 320 }, isAlive: true },
//     ])
//
//     const [gameLog, setGameLog] = useState<string[]>(["🎮 Jeu Super Mario démarré!"])
//
//     // Simulation des patterns State et Decorator
//     const changeState = (newState: MarioState) => {
//         const oldState = mario.state
//         let newMario = { ...mario, state: newState }
//
//         // Pattern State - Comportements spécifiques selon l'état
//         switch (newState) {
//             case "Small":
//                 newMario = { ...newMario, maxHealth: 1, health: 1, strength: 10 }
//                 break
//             case "Super":
//                 newMario = { ...newMario, maxHealth: 2, health: 2, strength: 15 }
//                 break
//             case "Fire":
//                 newMario = { ...newMario, maxHealth: 2, health: 2, strength: 20 }
//                 break
//             case "Ice":
//                 newMario = { ...newMario, maxHealth: 2, health: 2, strength: 18 }
//                 break
//             case "Invincible":
//                 newMario = { ...newMario, strength: 30 }
//                 // Retour automatique après 5 secondes
//                 setTimeout(() => changeState(oldState), 5000)
//                 break
//         }
//
//         setMario(newMario)
//         addLog(`🔄 Pattern State: ${oldState} → ${newState}`)
//     }
//
//     const addPowerUp = (powerUp: PowerUp) => {
//         if (mario.powerUps.includes(powerUp)) return
//
//         const newPowerUps = [...mario.powerUps, powerUp]
//         let newMario = { ...mario, powerUps: newPowerUps }
//
//         // Pattern Decorator - Ajout de capacités
//         switch (powerUp) {
//             case "SuperPower":
//                 newMario = { ...newMario, strength: Math.floor(newMario.strength * 1.2), maxHealth: newMario.maxHealth + 1 }
//                 break
//             case "SpeedBoost":
//                 newMario = { ...newMario, speed: Math.floor(newMario.speed * 1.5) }
//                 // Effet temporaire
//                 setTimeout(() => removePowerUp("SpeedBoost"), 10000)
//                 break
//             case "Shield":
//                 newMario = { ...newMario, maxHealth: newMario.maxHealth + 2 }
//                 break
//             case "Flying":
//                 newMario = { ...newMario, speed: Math.floor(newMario.speed * 1.3) }
//                 break
//         }
//
//         newMario.health = Math.min(newMario.health + 1, newMario.maxHealth)
//         setMario(newMario)
//         addLog(`✨ Pattern Decorator: ${powerUp} ajouté!`)
//     }
//
//     const removePowerUp = (powerUp: PowerUp) => {
//         const newPowerUps = mario.powerUps.filter((p) => p !== powerUp)
//         setMario({ ...mario, powerUps: newPowerUps })
//         addLog(`❌ Power-up ${powerUp} expiré`)
//     }
//
//     const addLog = (message: string) => {
//         setGameLog((prev) => [...prev.slice(-9), message])
//     }
//
//     const attack = () => {
//         if (mario.energy < 20) return
//
//         setMario((prev) => ({ ...prev, isAttacking: true, energy: prev.energy - 20 }))
//
//         // Vérifier les collisions avec les ennemis
//         const newEnemies = enemies.map((enemy) => {
//             if (enemy.isAlive && Math.abs(enemy.position.x - mario.position.x) < 100) {
//                 const damage = mario.strength + (mario.state === "Fire" ? 10 : 0)
//                 const newHealth = enemy.health - damage
//                 addLog(`⚔️ Attaque sur ${enemy.type}: -${damage} dégâts`)
//
//                 if (newHealth <= 0) {
//                     addLog(`💀 ${enemy.type} vaincu! +100 points`)
//                     setMario((prev) => ({ ...prev, score: prev.score + 100 }))
//                     return { ...enemy, health: 0, isAlive: false }
//                 }
//                 return { ...enemy, health: newHealth }
//             }
//             return enemy
//         })
//
//         setEnemies(newEnemies)
//         setTimeout(() => setMario((prev) => ({ ...prev, isAttacking: false })), 500)
//     }
//
//     const jump = () => {
//         if (mario.isJumping) return
//
//         setMario((prev) => ({ ...prev, isJumping: true }))
//         addLog(`🦘 Mario saute! (État: ${mario.state})`)
//
//         setTimeout(() => {
//             setMario((prev) => ({ ...prev, isJumping: false }))
//         }, 800)
//     }
//
//     // Animation du canvas
//     useEffect(() => {
//         const canvas = canvasRef.current
//         if (!canvas) return
//
//         const ctx = canvas.getContext("2d")
//         if (!ctx) return
//
//         const animate = () => {
//             // Clear canvas
//             ctx.fillStyle = "#87CEEB"
//             ctx.fillRect(0, 0, canvas.width, canvas.height)
//
//             // Sol
//             ctx.fillStyle = "#8B4513"
//             ctx.fillRect(0, 350, canvas.width, 50)
//
//             // Mario
//             const marioY = mario.isJumping ? mario.position.y - 50 : mario.position.y
//
//             // Couleur selon l'état
//             let marioColor = "#FF0000" // Small Mario
//             switch (mario.state) {
//                 case "Super":
//                     marioColor = "#FF4500"
//                     break
//                 case "Fire":
//                     marioColor = "#FF6347"
//                     break
//                 case "Ice":
//                     marioColor = "#00BFFF"
//                     break
//                 case "Invincible":
//                     marioColor = mario.isAttacking ? "#FFD700" : "#FFFF00"
//                     break
//             }
//
//             ctx.fillStyle = marioColor
//             const marioSize = mario.state === "Small" ? 20 : 30
//             ctx.fillRect(mario.position.x, marioY, marioSize, marioSize)
//
//             // Effet d'attaque
//             if (mario.isAttacking) {
//                 ctx.fillStyle = mario.state === "Fire" ? "#FF4500" : mario.state === "Ice" ? "#00FFFF" : "#FFFF00"
//                 ctx.fillRect(mario.position.x + marioSize, marioY + 5, 20, 10)
//             }
//
//             // Power-ups visuels
//             mario.powerUps.forEach((powerUp, index) => {
//                 ctx.fillStyle = "#FFD700"
//                 ctx.fillRect(mario.position.x - 10, marioY - 15 - index * 8, 8, 8)
//             })
//
//             // Ennemis
//             enemies.forEach((enemy) => {
//                 if (!enemy.isAlive) return
//
//                 let enemyColor = "#8B4513"
//                 switch (enemy.type) {
//                     case "Goomba":
//                         enemyColor = "#8B4513"
//                         break
//                     case "Koopa":
//                         enemyColor = "#228B22"
//                         break
//                     case "Bowser":
//                         enemyColor = "#FF4500"
//                         break
//                 }
//
//                 ctx.fillStyle = enemyColor
//                 ctx.fillRect(enemy.position.x, enemy.position.y, 25, 25)
//
//                 // Barre de vie
//                 ctx.fillStyle = "#FF0000"
//                 ctx.fillRect(enemy.position.x, enemy.position.y - 10, 25, 3)
//                 ctx.fillStyle = "#00FF00"
//                 const healthWidth = (enemy.health / (enemy.type === "Bowser" ? 100 : 20)) * 25
//                 ctx.fillRect(enemy.position.x, enemy.position.y - 10, healthWidth, 3)
//             })
//
//             requestAnimationFrame(animate)
//         }
//
//         animate()
//     }, [mario, enemies])
//
//     // Régénération d'énergie
//     useEffect(() => {
//         const interval = setInterval(() => {
//             setMario((prev) => ({
//                 ...prev,
//                 energy: Math.min(prev.energy + 5, 100),
//             }))
//         }, 1000)
//
//         return () => clearInterval(interval)
//     }, [])
//
//     return (
//         <div className="min-h-screen bg-gradient-to-b from-blue-400 to-blue-600 p-4">
//             <div className="max-w-7xl mx-auto">
//                 <h1 className="text-4xl font-bold text-white text-center mb-8">🎮 Super Mario - Design Patterns Demo</h1>
//
//                 <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
//                     {/* Zone de jeu */}
//                     <div className="lg:col-span-2">
//                         <Card>
//                             <CardHeader>
//                                 <CardTitle>Zone de Jeu</CardTitle>
//                             </CardHeader>
//                             <CardContent>
//                                 <canvas
//                                     ref={canvasRef}
//                                     width={800}
//                                     height={400}
//                                     className="border-2 border-gray-300 rounded-lg w-full"
//                                 />
//
//                                 <div className="flex gap-2 mt-4 flex-wrap">
//                                     <Button onClick={jump} disabled={mario.isJumping}>
//                                         🦘 Sauter
//                                     </Button>
//                                     <Button onClick={attack} disabled={mario.energy < 20}>
//                                         ⚔️ Attaquer ({mario.energy}/100)
//                                     </Button>
//                                 </div>
//                             </CardContent>
//                         </Card>
//                     </div>
//
//                     {/* Panneau de contrôle */}
//                     <div className="space-y-4">
//                         {/* État de Mario */}
//                         <Card>
//                             <CardHeader>
//                                 <CardTitle>Pattern State - État de Mario</CardTitle>
//                             </CardHeader>
//                             <CardContent className="space-y-4">
//                                 <div className="flex items-center gap-2">
//                                     <span>État actuel:</span>
//                                     <Badge variant="outline" className="text-lg">
//                                         {mario.state}
//                                     </Badge>
//                                 </div>
//
//                                 <div className="space-y-2">
//                                     <div className="flex justify-between">
//                                         <span>Vie:</span>
//                                         <span>
//                       {mario.health}/{mario.maxHealth}
//                     </span>
//                                     </div>
//                                     <Progress value={(mario.health / mario.maxHealth) * 100} />
//                                 </div>
//
//                                 <div className="space-y-2">
//                                     <div className="flex justify-between">
//                                         <span>Énergie:</span>
//                                         <span>{mario.energy}/100</span>
//                                     </div>
//                                     <Progress value={mario.energy} />
//                                 </div>
//
//                                 <div className="grid grid-cols-2 gap-2">
//                                     <Button size="sm" onClick={() => changeState("Small")}>
//                                         Small
//                                     </Button>
//                                     <Button size="sm" onClick={() => changeState("Super")}>
//                                         Super
//                                     </Button>
//                                     <Button size="sm" onClick={() => changeState("Fire")}>
//                                         Fire
//                                     </Button>
//                                     <Button size="sm" onClick={() => changeState("Ice")}>
//                                         Ice
//                                     </Button>
//                                     <Button size="sm" onClick={() => changeState("Invincible")} className="col-span-2">
//                                         Invincible (5s)
//                                     </Button>
//                                 </div>
//                             </CardContent>
//                         </Card>
//
//                         {/* Power-ups */}
//                         <Card>
//                             <CardHeader>
//                                 <CardTitle>Pattern Decorator - Power-ups</CardTitle>
//                             </CardHeader>
//                             <CardContent className="space-y-4">
//                                 <div>
//                                     <span className="font-medium">Actifs:</span>
//                                     <div className="flex flex-wrap gap-1 mt-2">
//                                         {mario.powerUps.length > 0 ? (
//                                             mario.powerUps.map((powerUp, index) => (
//                                                 <Badge key={index} variant="secondary">
//                                                     {powerUp}
//                                                 </Badge>
//                                             ))
//                                         ) : (
//                                             <span className="text-muted-foreground">Aucun</span>
//                                         )}
//                                     </div>
//                                 </div>
//
//                                 <Separator />
//
//                                 <div className="grid grid-cols-2 gap-2">
//                                     <Button size="sm" onClick={() => addPowerUp("SuperPower")}>
//                                         💪 Super
//                                     </Button>
//                                     <Button size="sm" onClick={() => addPowerUp("SpeedBoost")}>
//                                         ⚡ Vitesse
//                                     </Button>
//                                     <Button size="sm" onClick={() => addPowerUp("Shield")}>
//                                         🛡️ Bouclier
//                                     </Button>
//                                     <Button size="sm" onClick={() => addPowerUp("Flying")}>
//                                         🪶 Vol
//                                     </Button>
//                                 </div>
//
//                                 <div className="text-sm space-y-1">
//                                     <div>Force: {mario.strength}</div>
//                                     <div>Vitesse: {mario.speed}%</div>
//                                     <div>Score: {mario.score}</div>
//                                 </div>
//                             </CardContent>
//                         </Card>
//
//                         {/* Log du jeu */}
//                         <Card>
//                             <CardHeader>
//                                 <CardTitle>Journal des Actions</CardTitle>
//                             </CardHeader>
//                             <CardContent>
//                                 <div className="space-y-1 text-sm max-h-40 overflow-y-auto">
//                                     {gameLog.map((log, index) => (
//                                         <div key={index} className="text-muted-foreground">
//                                             {log}
//                                         </div>
//                                     ))}
//                                 </div>
//                             </CardContent>
//                         </Card>
//                     </div>
//                 </div>
//             </div>
//         </div>
//     )
// }
